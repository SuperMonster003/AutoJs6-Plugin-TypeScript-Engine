"""Generate ten localized README, changelog and Plugin Center instruction files; --check never writes."""
import argparse
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
LANGUAGES = ("en", "ar", "es", "fr", "ja", "ko", "ru", "zh-Hans", "zh-Hant-HK", "zh-Hant-TW")

# The Plugin Center instruction (app/src/main/res/raw*/plugin_instruction.md, ten locales plus the
# English default) is rendered from .readme/template_plugin_instruction.md with the instruction_*
# keys only (D:/idea-projects/AUTOJS6_PLUGIN_INSTRUCTION_AGENTS.md). Generated files are never edited by hand.
ANDROID_INSTRUCTION_DIRECTORIES = {
    "zh-Hans": "raw-zh",
    "zh-Hant-HK": "raw-zh-rHK",
    "zh-Hant-TW": "raw-zh-rTW",
    "en": "raw-en",
    "fr": "raw-fr",
    "es": "raw-es",
    "ja": "raw-ja",
    "ko": "raw-ko",
    "ru": "raw-ru",
    "ar": "raw-ar",
}
ANDROID_INSTRUCTION_DEFAULT_LANGUAGE = "en"

# Plugin-center instruction copy lives in its own keys and never borrows README fields.
INSTRUCTION_KEY_PREFIX = "instruction_"
INSTRUCTION_LIST_KEYS = [
    "instruction_start_steps",
    "instruction_features",
    "instruction_script_notes",
    "instruction_requirements",
]
INSTRUCTION_FAQ_KEY = "instruction_faq"
INSTRUCTION_REQUIRED_KEYS = [
    "instruction_p_what",
    "instruction_h3_start",
    "instruction_start_steps",
    "instruction_h3_requirements",
    "instruction_requirements",
]
INSTRUCTION_SOURCE_LANGUAGE = "zh-Hans"


def render(template, values):
    return re.sub(r"\{\{\s*(\w+)\s*\}\}", lambda m: str(values[m[1]]), template)


def numbered_list(items):
    return "\n".join(f"{index}. {item}" for index, item in enumerate(items, start=1))


def bullet_list(items):
    return "\n".join(f"- {item}" for item in items)


def shape_of(value):
    if isinstance(value, dict):
        return ("dict", tuple(sorted(value)))
    if isinstance(value, list):
        return ("list", len(value), tuple(shape_of(item) for item in value))
    return type(value).__name__


def validate_instruction_sources(raw_languages):
    reference = {k: v for k, v in raw_languages[INSTRUCTION_SOURCE_LANGUAGE].items() if k.startswith(INSTRUCTION_KEY_PREFIX)}
    for code, content in raw_languages.items():
        instruction = {k: v for k, v in content.items() if k.startswith(INSTRUCTION_KEY_PREFIX)}
        for key in INSTRUCTION_REQUIRED_KEYS:
            if key not in instruction:
                raise ValueError(f"Instruction language {code!r} is missing {key!r}")
        if set(instruction) != set(reference):
            raise ValueError(f"Instruction keys of {code!r} differ from {INSTRUCTION_SOURCE_LANGUAGE!r}: {sorted(set(instruction) ^ set(reference))}")
        for key, value in instruction.items():
            if shape_of(value) != shape_of(reference[key]):
                raise ValueError(f"Instruction field {key!r} of {code!r} does not match the {INSTRUCTION_SOURCE_LANGUAGE!r} shape")
            if key in INSTRUCTION_LIST_KEYS:
                valid = isinstance(value, list) and value and all(isinstance(item, str) and item for item in value)
            elif key == INSTRUCTION_FAQ_KEY:
                valid = isinstance(value, list) and value and all(
                    isinstance(item, dict) and set(item) == {"q", "a"} and all(isinstance(text, str) and text for text in item.values())
                    for item in value
                )
            else:
                valid = isinstance(value, str) and value
            if not valid:
                raise ValueError(f"Instruction field {key!r} of {code!r} is empty or malformed")
            # UI names are quoted with ASCII double quotes; an odd count means a quote was swallowed on the way in.
            texts = [value] if isinstance(value, str) else [
                text for item in value for text in (item.values() if isinstance(item, dict) else [item])
            ]
            for text in texts:
                if text.count('"') % 2:
                    raise ValueError(f"Instruction field {key!r} of {code!r} has an unpaired double quote: {text[:60]!r}")


def render_nested(value, values):
    if isinstance(value, str):
        return render(value, values)
    if isinstance(value, list):
        return [render_nested(item, values) for item in value]
    return {key: render_nested(item, values) for key, item in value.items()}


def instruction_faq(items):
    return "\n\n".join(f"**{item['q']}**\n\n{item['a']}" for item in items)


def build_instruction_values(code, localized, common):
    """Only instruction_* keys reach the instruction template, so it cannot borrow README copy; common values such as repo_url are filled in."""
    values = {key: render_nested(value, common) for key, value in localized[code].items() if key.startswith(INSTRUCTION_KEY_PREFIX)}
    for key in INSTRUCTION_LIST_KEYS:
        if key in values:
            values[f"placeholder_{key}"] = (numbered_list if key == "instruction_start_steps" else bullet_list)(values[key])
    if INSTRUCTION_FAQ_KEY in values:
        values[f"placeholder_{INSTRUCTION_FAQ_KEY}"] = instruction_faq(values[INSTRUCTION_FAQ_KEY])
    return values

def build_artifacts(root):
    common = json.loads((root / ".readme/common.json").read_text(encoding="utf-8"))
    readme_template = (root / ".readme/template_readme.md").read_text(encoding="utf-8")
    changelog_template = (root / ".changelog/template_changelog.md").read_text(encoding="utf-8")
    localized = {code: json.loads((root / f".readme/lang_{code}.json").read_text(encoding="utf-8")) for code in LANGUAGES}
    artifacts = {}
    for code in LANGUAGES:
        values = {**common, **localized[code], "code": code}
        values["languages"] = " | ".join(f"[{localized[item]['language']}]({common['repo_url']}/blob/master/.readme/README-{item}.md)" for item in LANGUAGES)
        content = render(readme_template, values)
        artifacts[root / f".readme/README-{code}.md"] = content
        if code == "zh-Hans": artifacts[root / "README.md"] = content
        data = json.loads((root / f".changelog/lang_{code}.json").read_text(encoding="utf-8"))
        lines = []
        for version, release in data["$data"].items():
            lines += [f"# {version}", "", f"###### {release['released_date']}", ""]
            for category in ("hint", "feature", "fix", "improvement", "dependency"):
                for entry in release.get(category, []): lines.append(f"* `{data['changelog_label_' + category]}` {entry}")
            lines.append("")
        text = render(changelog_template, {**data, "placeholder_release_history": "\n".join(lines).rstrip()}).rstrip() + "\n"
        artifacts[root / f"app/src/main/assets/doc/CHANGELOG-{code}.md"] = text
    validate_instruction_sources(localized)
    instruction_template = (root / ".readme/template_plugin_instruction.md").read_text(encoding="utf-8")
    for code in LANGUAGES:
        content = render(instruction_template, build_instruction_values(code, localized, common))
        artifacts[root / "app/src/main/res" / ANDROID_INSTRUCTION_DIRECTORIES[code] / "plugin_instruction.md"] = content
        if code == ANDROID_INSTRUCTION_DEFAULT_LANGUAGE: artifacts[root / "app/src/main/res/raw/plugin_instruction.md"] = content
    return artifacts


def finish_outputs(artifacts, check):
    drift = [p for p, text in artifacts.items() if not p.is_file() or p.read_text(encoding="utf-8") != text]
    if check:
        for path in drift: print(f"Out of date: {path}", file=sys.stderr)
        return 1 if drift else 0
    for path, text in artifacts.items():
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(text, encoding="utf-8", newline="\n")
    return 0


def validate_root_documents(root):
    extras = sorted(
        path.name for path in root.iterdir()
        if path.is_file() and path.name != "README.md"
        and re.fullmatch(r"(?:README|CHANGELOG)(?:[._-].*)?", path.name, re.IGNORECASE)
    )
    if extras:
        raise SystemExit(
            "Unexpected root documentation: " + ", ".join(extras)
            + ". Keep only README.md at the root; use .readme/, app/src/main/assets/doc/, or docs/."
        )


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    validate_root_documents(ROOT)
    artifacts = build_artifacts(ROOT)
    result = finish_outputs(artifacts, args.check)
    print(f"MARKDOWN_{'FAIL' if result else 'OK'} artifacts={len(artifacts)}")
    return result


if __name__ == "__main__": sys.exit(main())

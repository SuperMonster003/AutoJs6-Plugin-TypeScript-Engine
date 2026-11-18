TypeScript Engine permet à AutoJs6 d'exécuter du TypeScript: quand vous exécutez un fichier `.ts`, `.tsx`, `.mts` ou `.cts`, ce plugin le vérifie et le compile avec TypeScript 6.0.3 intégré, puis le JavaScript produit s'exécute sur le moteur Rhino d'AutoJs6 ou avec le plugin Node.js Runtime. Inutile de lancer `tsc` vous-même.

### Prise en main

1. Activez ce plugin dans le Centre des plugins d'AutoJs6.
2. Créez dans AutoJs6 un fichier qui se termine par `.ts` et écrivez-y du code TypeScript; voir l'exemple ci-dessous.
3. Exécutez le fichier comme d'habitude. Après une compilation réussie, le script s'exécute sur le moteur Rhino; en cas d'échec, des diagnostics avec l'emplacement des fichiers s'affichent et aucun ancien résultat n'est exécuté.

### Fonctionnalités principales

- **Vérification des types**: les erreurs de type et de syntaxe sont signalées à la compilation, et le script ne s'exécute pas tant qu'il en reste.
- **Rhino et Node.js**: les scripts et projets ordinaires s'exécutent sur le moteur Rhino d'AutoJs6; les projets qui déclarent `"type": "node"` s'exécutent avec le plugin Node.js Runtime, avec les modules ES et le `await` de premier niveau.
- **Interface TSX**: les projets Rhino peuvent écrire des interfaces AutoJs6 dans des fichiers `.tsx` (avec `"ui";` sur la première ligne).
- **Emplacements dans la source**: les diagnostics de compilation et les piles d'appels à l'exécution renvoient à la source TypeScript, et non au JavaScript produit.
- **Réglages du projet**: le fichier `tsconfig.json` à la racine du projet peut définir des options de compilation comme `strict`, `target` et `paths`.

### Utilisation dans les scripts

Un script minimal, par exemple `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

Un projet à plusieurs fichiers indique son entrée `.ts` dans `project.json`; ajouter `"type": "node"` le fait exécuter par le plugin Node.js Runtime:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Les scripts Rhino ciblent ES2018, et `class` et les fonctions async sont émis tels quels; leur exécution demande AutoJs6 6.8.0 ou version ultérieure.
- Ne définissez pas `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` ni `types` dans `tsconfig.json`: ce plugin les gère.
- Les projets Node.js ne prennent pas en charge `.tsx`; les packages npm qui demandent une compilation native (addons) ou ont des scripts d'installation ne sont pas pris en charge.
- Chaque compilation dure au plus 30 secondes par défaut.

### Prérequis

- Android 7.0 ou version ultérieure et AutoJs6 6.8.0 ou version ultérieure.
- Chrome ou Android System WebView 119 ou version ultérieure, car le compilateur s'exécute dans WebView.
- Le plugin Node.js Runtime est nécessaire pour les projets Node.js; les scripts Rhino n'en ont pas besoin.
- AutoJs6 et ce plugin doivent être signés avec la même signature.

### Questions fréquentes

**L'exécution signale `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

Le compilateur n'a pas pu démarrer. La cause la plus fréquente est une WebView antérieure à 119; la console indique alors la version requise et la version actuelle. Mettez à jour Android System WebView ou Chrome depuis la boutique d'applications, puis réessayez.

**L'exécution signale `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

La source contient des erreurs de type ou de syntaxe, donc rien n'a été exécuté. Corrigez-les d'après le nom de fichier, la ligne, la colonne et le numéro TS des diagnostics, puis relancez.

**L'exécution signale `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 n'a reçu aucun résultat de compilation: ce plugin n'est pas installé, pas activé ou ne correspond pas à la version d'AutoJs6. Activez ce plugin dans le Centre des plugins et vérifiez que les deux proviennent de la même source de publication.

**L'exécution signale `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

La compilation a dépassé son délai (30 secondes par défaut). Cherchez des types trop complexes ou réduisez les fichiers compilés par le projet.

Les types de projet, les réglages et les codes d'erreur sont décrits dans le [démarrage rapide (chinois simplifié)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) et la [liste des codes d'erreur (chinois simplifié)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md); pour plus d'informations, voir la [page du projet](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).

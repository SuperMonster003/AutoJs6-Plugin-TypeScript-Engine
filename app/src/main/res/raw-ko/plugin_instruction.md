TypeScript Engine은 AutoJs6가 TypeScript를 실행하게 합니다. `.ts`, `.tsx`, `.mts`, `.cts` 파일을 실행하면 이 플러그인이 내장된 TypeScript 6.0.3으로 소스 코드를 검사하고 컴파일하며, 생성된 JavaScript는 AutoJs6의 Rhino 엔진이나 Node.js Runtime 플러그인이 실행합니다. `tsc`를 직접 실행할 필요가 없습니다.

### 시작하기

1. AutoJs6 플러그인 센터에서 이 플러그인을 활성화합니다.
2. AutoJs6에서 `.ts`로 끝나는 파일을 새로 만들고 TypeScript 코드를 작성합니다. 예시는 아래를 참고하세요.
3. 평소처럼 파일을 실행합니다. 컴파일에 성공하면 스크립트는 Rhino 엔진에서 실행됩니다. 컴파일에 실패하면 파일 위치가 담긴 진단이 표시되며 이전 결과는 실행되지 않습니다.

### 주요 기능

- **타입 검사**: 타입 오류와 문법 오류를 컴파일할 때 알려 주며, 오류가 남아 있으면 스크립트를 실행하지 않습니다.
- **Rhino와 Node.js**: 일반 스크립트와 프로젝트는 AutoJs6의 Rhino 엔진에서 실행됩니다. `"type": "node"`를 선언한 프로젝트는 Node.js Runtime 플러그인에서 실행되며 ES module과 최상위 `await`를 지원합니다.
- **TSX UI**: Rhino 프로젝트는 `.tsx` 파일로 AutoJs6 UI를 작성할 수 있습니다 (첫 줄에 `"ui";` 작성).
- **소스 위치 표시**: 컴파일 진단과 실행 중 스택 트레이스는 생성된 JavaScript가 아니라 TypeScript 소스의 위치를 가리킵니다.
- **프로젝트 설정**: 프로젝트 루트의 `tsconfig.json`에서 `strict`, `target`, `paths` 같은 컴파일러 옵션을 설정할 수 있습니다.

### 스크립트에서 사용하기

가장 간단한 스크립트의 예 (`hello.ts`):

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

여러 파일로 된 프로젝트는 `project.json`에서 진입점을 `.ts` 파일로 지정합니다. `"type": "node"`를 추가하면 Node.js Runtime 플러그인이 실행합니다:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino 스크립트는 ES2018을 대상으로 컴파일되며 `class`와 async 함수가 그대로 출력되므로 실행하려면 AutoJs6 6.8.0 이상이 필요합니다.
- `tsconfig.json`에서 `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit`, `types`는 설정하지 마세요. 이 플러그인이 관리합니다.
- Node.js 프로젝트는 `.tsx`를 지원하지 않습니다. 네이티브 빌드가 필요한 npm 패키지 (addon) 와 설치 스크립트가 있는 npm 패키지는 지원하지 않습니다.
- 한 번의 컴파일은 기본적으로 최대 30초입니다.

### 요구 사항

- Android 7.0 이상, AutoJs6 6.8.0 이상.
- 컴파일러가 WebView에서 실행되므로 Chrome 또는 Android System WebView 119 이상이 필요합니다.
- Node.js 프로젝트를 실행하려면 Node.js Runtime 플러그인이 필요합니다. Rhino 스크립트에는 필요하지 않습니다.
- AutoJs6와 이 플러그인은 같은 서명을 사용해야 합니다.

### 자주 묻는 질문

**실행 시 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`이 표시되는 경우**

컴파일러를 시작하지 못했습니다. 가장 흔한 원인은 WebView가 119보다 오래된 경우이며, 이때 콘솔에 필요한 버전과 현재 버전이 표시됩니다. 앱 스토어에서 Android System WebView나 Chrome을 업데이트한 뒤 다시 시도하세요.

**실행 시 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`가 표시되는 경우**

소스 코드에 타입 또는 문법 오류가 있어 실행되지 않았습니다. 진단에 나온 파일 이름, 줄, 열, TS 번호를 보고 고친 뒤 다시 실행하세요.

**실행 시 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`가 표시되는 경우**

AutoJs6가 컴파일 결과를 받지 못했습니다. 이 플러그인이 설치되지 않았거나, 활성화되지 않았거나, AutoJs6 버전과 맞지 않습니다. 플러그인 센터에서 이 플러그인을 활성화하고 둘이 같은 배포처에서 받은 것인지 확인하세요.

**실행 시 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`이 표시되는 경우**

컴파일이 제한 시간 (기본 30초) 을 넘었습니다. 지나치게 복잡한 타입이 없는지 확인하거나 프로젝트에서 컴파일하는 파일을 줄이세요.

프로젝트 유형, 설정, 오류 코드는 [빠른 시작 (중국어 간체)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md)과 [오류 코드 목록 (중국어 간체)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md)에서, 그 밖의 정보는 [프로젝트 페이지](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine)에서 확인하세요.

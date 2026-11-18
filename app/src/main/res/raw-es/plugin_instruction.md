TypeScript Engine permite que AutoJs6 ejecute TypeScript: cuando ejecuta un archivo `.ts`, `.tsx`, `.mts` o `.cts`, este plugin lo comprueba y lo compila con TypeScript 6.0.3 integrado, y el JavaScript generado se ejecuta después en el motor Rhino de AutoJs6 o con el plugin Node.js Runtime. No hace falta ejecutar `tsc` a mano.

### Primeros pasos

1. Active este plugin en el Centro de plugins de AutoJs6.
2. Cree en AutoJs6 un archivo que termine en `.ts` y escriba código TypeScript en él; vea el ejemplo más abajo.
3. Ejecute el archivo como de costumbre. Tras una compilación correcta, el script se ejecuta en el motor Rhino; si la compilación falla, se muestran diagnósticos con la ubicación de los archivos y no se ejecuta ningún resultado antiguo.

### Funciones principales

- **Comprobación de tipos**: los errores de tipo y de sintaxis se informan al compilar, y el script no se ejecuta mientras queden errores.
- **Rhino y Node.js**: los scripts y proyectos normales se ejecutan en el motor Rhino de AutoJs6; los proyectos que declaran `"type": "node"` se ejecutan con el plugin Node.js Runtime, con módulos ES y `await` de nivel superior.
- **Interfaz TSX**: los proyectos Rhino pueden crear interfaces de AutoJs6 en archivos `.tsx` (con `"ui";` en la primera línea).
- **Ubicaciones en el código fuente**: los diagnósticos de compilación y las pilas de llamadas en tiempo de ejecución señalan el código TypeScript, no el JavaScript generado.
- **Configuración del proyecto**: el `tsconfig.json` de la raíz del proyecto puede fijar opciones del compilador como `strict`, `target` y `paths`.

### Uso en scripts

Un script mínimo, por ejemplo `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

Un proyecto de varios archivos apunta su entrada a un archivo `.ts` en `project.json`; si se añade `"type": "node"`, lo ejecuta el plugin Node.js Runtime:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Los scripts Rhino tienen como destino ES2018, y `class` y las funciones async se emiten tal cual, por lo que necesitan AutoJs6 6.8.0 o posterior para ejecutarse.
- No defina `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` ni `types` en `tsconfig.json`; este plugin los gestiona.
- Los proyectos Node.js no admiten `.tsx`; no se admiten los paquetes npm que necesitan compilación nativa (addons) ni los que tienen scripts de instalación.
- Cada compilación dura como máximo 30 segundos de forma predeterminada.

### Requisitos

- Android 7.0 o posterior y AutoJs6 6.8.0 o posterior.
- Chrome o Android System WebView 119 o posterior, porque el compilador se ejecuta en WebView.
- Los proyectos Node.js necesitan el plugin Node.js Runtime; los scripts Rhino no.
- AutoJs6 y este plugin deben estar firmados con la misma firma.

### Preguntas frecuentes

**La ejecución indica `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

El compilador no pudo iniciarse. La causa más habitual es una WebView anterior a 119, y entonces la consola indica la versión necesaria y la actual. Actualice Android System WebView o Chrome desde la tienda de aplicaciones y vuelva a intentarlo.

**La ejecución indica `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

El código tiene errores de tipo o de sintaxis, así que no se ejecutó nada. Corríjalos con el nombre de archivo, la línea, la columna y el número TS de los diagnósticos y vuelva a ejecutar.

**La ejecución indica `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 no recibió ningún resultado de compilación: este plugin no está instalado, no está activado o no corresponde a la versión de AutoJs6. Active este plugin en el Centro de plugins y asegúrese de que ambos procedan de la misma fuente de publicación.

**La ejecución indica `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

La compilación superó su límite de tiempo (30 segundos de forma predeterminada). Busque tipos demasiado complejos o reduzca los archivos que compila el proyecto.

Los tipos de proyecto, la configuración y los códigos de error están en el [inicio rápido (chino simplificado)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) y la [lista de códigos de error (chino simplificado)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md); más información en la [página del proyecto](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).

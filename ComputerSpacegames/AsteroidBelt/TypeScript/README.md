# AsteroidBeltTypeScript

<!-- folder-current:begin -->
## Current folder contents

Folder: `Samples/AsteroidBelt/AsteroidBeltTypeScript`. Inventory is derived from Git-visible files, including untracked additions; ignored build outputs, dependencies, caches, and local state are excluded.

This folder contains **4 files** and **0 child folders**, plus folder documentation.

### Files in this folder

| File | Contents |
|---|---|
| [.gitignore](.gitignore) | Git exclusions for generated outputs and local files. |
| [AsteroidBelt.ts](AsteroidBelt.ts) | TypeScript source; compile it to JavaScript before running with Node.js 12. |
| [runtime.d.ts](runtime.d.ts) | Type declarations for runtime globals used by the TypeScript sample. |
| [tsconfig.json](tsconfig.json) | TypeScript compiler settings and source selection. |

### Run the TypeScript sample

Open this folder in VS Code and press **F5**, selecting **Debug Asteroid Belt**. The local `.vscode` configuration compiles first and uses the integrated terminal for keyboard input. These machine-local settings are Git-ignored.

From a terminal in this folder:

```powershell
tsc --project tsconfig.json
node .\dist\AsteroidBelt.js
```

Node.js 12 cannot execute TypeScript annotations directly. The compiler emits JavaScript and source maps into `dist/`.

Refresh/check this inventory with [TestBench/update_folder_docs.py](../../../TestBench/update_folder_docs.py). Detailed prose below is retained design or dated implementation history; use this inventory for the current file layout and the linked source for behavior.
<!-- folder-current:end -->


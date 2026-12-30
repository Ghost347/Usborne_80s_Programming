# AsteroidBelt

<!-- folder-current:begin -->
## Current folder contents

Folder: `Samples/AsteroidBelt/AsteroidBeldCs`. Inventory is derived from Git-visible files, including untracked additions; ignored build outputs, dependencies, caches, and local state are excluded.

This subtree contains **1 .NET project** and **2 C# source files** (2 non-generated, non-placeholder files). Counts include child folders.
Source presence describes the repository layout; it does not establish build success, test results, or full feature coverage.

### Project configuration

- [AsteroidBelt.csproj](AsteroidBelt.csproj): .NET project targeting `net10.0`.
  Output type: `Exe`. The root `AsteroidBelt.cs` is compiled; the secondary source copy in `Cs/` is retained and excluded from compilation.
- [Root Directory.Build.props](../../../Directory.Build.props) adds the shared `Common` project reference; other MSBuild imports and conditions can affect evaluated settings.

### Child folders

| Folder | Immediate contents |
|---|---|
| [Cs](Cs/README.md) | 1 files, plus folder documentation. |

### Files in this folder

| File | Contents |
|---|---|
| [AsteroidBelt.csproj](AsteroidBelt.csproj) | .NET project targeting `net10.0`. |
| [AsteroidBelt.slnx](AsteroidBelt.slnx) | .NET solution and project grouping. |
| [AsteroidBelt.cs](AsteroidBelt.cs) | C# entry-point, partial implementation, or shared source. |

Refresh/check this inventory with [TestBench/update_folder_docs.py](../../../TestBench/update_folder_docs.py). Detailed prose below is retained design or dated implementation history; use this inventory for the current file layout and the linked source for behavior.
<!-- folder-current:end -->


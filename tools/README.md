# Repository Maintenance Tools

Run the read-only validator from the repository root:

~~~powershell
python tools/validate_library.py
~~~

Or run the PowerShell wrapper:

~~~powershell
.\tools\validate-library.ps1
~~~

It checks catalogue structure, IDs, paths, unregistered resources, bundle markers, line ranges, SVG/XML syntax, Android VectorDrawable roots, raster signatures, exact duplicate files and possible identical vector geometry.

PASS means the check succeeded. WARNING means inspect manually; warnings never trigger an automatic merge. ERROR means correct the repository inconsistency before completing the change.

The script never changes or deletes repository files. It uses only Python's standard library and needs no network, RL Browser, database or GitHub Actions.

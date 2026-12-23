$ErrorActionPreference = 'Stop'
$scriptPath = Join-Path $PSScriptRoot 'validate_library.py'
python $scriptPath @args
exit $LASTEXITCODE

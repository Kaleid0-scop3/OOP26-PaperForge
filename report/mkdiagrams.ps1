$ErrorActionPreference = 'Stop'

$diagramDirectory = Join-Path $PSScriptRoot 'diagram'
$imageDirectory = Join-Path $PSScriptRoot 'img'
$diagrams = Get-ChildItem -LiteralPath $diagramDirectory -Filter '*.mmd' -File

if ($diagrams.Count -eq 0) {
    throw "No Mermaid diagrams found in '$diagramDirectory'."
}

foreach ($diagram in $diagrams) {
    $outputPath = Join-Path $imageDirectory "$($diagram.BaseName).png"

    & npx.cmd --yes -p '@mermaid-js/mermaid-cli' mmdc `
        --input $diagram.FullName `
        --size 2000 `
        -b transparent `
        -t neutral `
        -o $outputPath

    if ($LASTEXITCODE -ne 0) {
        throw "Mermaid CLI failed for '$($diagram.Name)' with exit code $LASTEXITCODE."
    }
}

#!/usr/bin/env bash

diagramDir="./diagram"
imgDir="./img"

for diagram in "$diagramDir"/*.mmd; do
    imgFile="$(basename "$diagram" .mmd).png"
    npx --yes -p @mermaid-js/mermaid-cli mmdc \
        --input "$diagram" \
        --size 2000 \
        -b transparent \
        -t neutral \
        -o "$imgDir/$imgFile"
done

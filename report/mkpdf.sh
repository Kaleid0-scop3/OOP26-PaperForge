#!/usr/bin/env bash

latexmk report.tex -pdf -auxdir=build
mv report.pdf ../report.pdf

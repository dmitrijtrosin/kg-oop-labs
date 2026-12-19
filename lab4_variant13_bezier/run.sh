#!/bin/sh
cd "$(dirname "$0")"
mkdir -p out && javac -encoding UTF-8 -d out src/lab4bezier/*.java && java -cp out lab4bezier.Main

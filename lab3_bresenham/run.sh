#!/bin/sh
cd "$(dirname "$0")"
mkdir -p out && javac -encoding UTF-8 -d out src/lab3/*.java && java -cp out lab3.Main

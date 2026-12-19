#!/bin/sh
cd "$(dirname "$0")"
mkdir -p out && javac -encoding UTF-8 -d out src/lab2/*.java && java -cp out lab2.Main

#!/bin/sh
cd "$(dirname "$0")"
mkdir -p out && javac -encoding UTF-8 -d out src/lab4parabola/*.java && java -cp out lab4parabola.Main

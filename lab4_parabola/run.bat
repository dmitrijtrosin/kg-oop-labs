@echo off
chcp 65001 >nul
cd /d %~dp0
if not exist out mkdir out
javac -encoding UTF-8 -d out src\lab4parabola\*.java && java -cp out lab4parabola.Main
pause

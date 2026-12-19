@echo off
chcp 65001 >nul
cd /d %~dp0
if not exist out mkdir out
javac -encoding UTF-8 -d out src\lab1\*.java && java -cp out lab1.Main
pause

@echo off
setlocal
pushd "%~dp0"
if not exist out mkdir out
(for /r src %%f in (*.java) do @echo "%%f") > out\sources.txt
javac -encoding UTF-8 -d out @out/sources.txt
if errorlevel 1 exit /b 1
java -cp out ru.edu.pr07.SelfCheck %*
exit /b %errorlevel%

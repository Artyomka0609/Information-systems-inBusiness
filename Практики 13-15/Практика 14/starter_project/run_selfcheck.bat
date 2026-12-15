@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
if not defined JAVA_HOME (
    for /d %%D in ("%USERPROFILE%\.jdks\*") do if exist "%%D\bin\javac.exe" set "JAVA_HOME=%%~fD"
)
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
if not exist out mkdir out
javac --release 21 -encoding UTF-8 -d out src\main\java\ru\edu\pr11\*.java
if errorlevel 1 exit /b 1
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp out ru.edu.pr11.SelfCheck %*
exit /b %errorlevel%

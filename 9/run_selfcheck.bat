@echo off
setlocal
cd /d "%~dp0"
set "jdkbin="
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "jdkbin=%JAVA_HOME%\bin\"
if not defined jdkbin for /d %%J in ("%USERPROFILE%\.jdks\openjdk-26*") do if exist "%%J\bin\javac.exe" set "jdkbin=%%J\bin\"
if not exist out mkdir out
"%jdkbin%javac.exe" --release 17 -encoding UTF-8 -d out src\ru\edu\pr06\*.java
if errorlevel 1 exit /b 1
"%jdkbin%java.exe" -cp out ru.edu.pr06.SelfCheck %*
exit /b %errorlevel%

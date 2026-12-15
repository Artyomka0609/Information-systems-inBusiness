@echo off
setlocal
cd /d "%~dp0starter_project"
echo SAMPLE
call run.bat
if errorlevel 1 goto done
echo.
echo SELF-CHECK
call run_selfcheck.bat
:done
pause

@echo off
cd /d "%~dp0"
javac YouthBeneficiaryGUI.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Make sure the JDK is installed and YouthBeneficiaryGUI.java is in this folder.
    pause
    exit /b
)
start javaw YouthBeneficiaryGUI

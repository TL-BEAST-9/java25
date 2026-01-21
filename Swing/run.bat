@echo off
setlocal enabledelayedexpansion

:menu
cls
echo ===============================
echo Java Program Compiler/Runner
echo ===============================
echo 1. Compile only
echo 2. Compile and Run
echo 3. Compile with Classpath
echo 4. Compile and Run with Classpath
echo 5. Exit
echo ===============================
set /p choice=Enter your choice: 

if "%choice%"=="1" goto askfilename
if "%choice%"=="2" goto askfilename
if "%choice%"=="3" goto askfilename
if "%choice%"=="4" goto askfilename
if "%choice%"=="5" exit

echo Invalid choice.
pause
goto menu

:askfilename
echo.
set /p filename=Enter the Java filename (without .extension): 
if "!filename!"=="" (
    echo Filename cannot be empty.
    pause
    goto menu
)

if "%choice%"=="1" goto compile
if "%choice%"=="2" goto compileRun
if "%choice%"=="3" goto compileCP
if "%choice%"=="4" goto compileRunCP

:compile
echo ===============================
echo Compiling !filename!.java...
echo ===============================
javac -cp ".;lib/mysql-connector-j-9.3.0.jar" !filename!.java
if !errorlevel! neq 0 (
    echo ** Compilation failed.
    pause
    goto menu
)
echo ** Compilation successful.
pause
goto menu

:compileRun
echo ===============================
echo Compiling and Running !filename!.java...
echo ===============================
javac -cp ".;lib/mysql-connector-j-9.3.0.jar" !filename!.java
if !errorlevel! neq 0 (
    echo ** Compilation failed.
    pause
    goto menu
)

echo ** Compilation successful.
echo Running...
java -cp ".;lib/mysql-connector-j-9.3.0.jar" !filename!
pause
goto menu

:compileCP
echo ===============================
echo Compiling !filename!.java with Classpath...
echo ===============================
javac -cp ".;lib/mysql-connector-j-9.3.0.jar;d:\java25\;." !filename!.java
if !errorlevel! neq 0 (
    echo ** Compilation failed.
    pause
    goto menu
)
echo ** Compilation successful.
pause
goto menu

:compileRunCP
echo ===============================
echo Compiling and Running !filename!.java with Classpath...
echo ===============================
javac -cp ".;lib/mysql-connector-j-9.3.0.jar;d:\java25\;." !filename!.java
if !errorlevel! neq 0 (
    echo ** Compilation failed.
    pause
    goto menu
)

echo ** Compilation successful.
echo Running...
java -cp ".;lib/mysql-connector-j-9.3.0.jar;d:\java25\;." !filename!
pause
goto menu
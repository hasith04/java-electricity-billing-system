@echo off
cd /d "%~dp0"

if not exist out mkdir out

echo Compiling...
javac -encoding UTF-8 -cp "lib\flatlaf-3.5.4.jar;mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" -d out -sourcepath src src\App.java src\db\*.java src\theme\*.java src\ui\*.java src\ui\panels\*.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

echo Starting PowerGrid...
java -cp "out;lib\flatlaf-3.5.4.jar;mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" App

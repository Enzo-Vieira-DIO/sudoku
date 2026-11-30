@echo off
REM Sudoku runner script for Windows

echo Building...
mvn clean compile -q

if "%~1"=="" (
    echo Usage: run.bat "0,0;4,true 1,0;7,false ..." [--gui^|-g]
    exit /b 1
)

echo Running: java -cp target/classes br.com.dio.Main %*
java -cp target/classes br.com.dio.Main %*
@echo off
setlocal
REM Update these paths to match your installation.
set "JAVAFX_LIB=C:\javafx-sdk-21\lib"
set "MYSQL_JAR=lib\mysql-connector-j.jar"
set "OUT=out"
if not exist "%OUT%" mkdir "%OUT%"
if not exist "%MYSQL_JAR%" (
  echo MySQL Connector/J JAR not found at %MYSQL_JAR%
  echo Copy the downloaded Connector/J JAR into lib and rename it mysql-connector-j.jar
  pause
  exit /b 1
)
dir /s /b src\main\java\*.java > sources.txt
javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp "%MYSQL_JAR%" -d "%OUT%" @sources.txt
if errorlevel 1 (
  echo Compilation failed. Check JDK, JavaFX SDK path and Connector/J path.
  pause
  exit /b 1
)
java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp "%OUT%;%MYSQL_JAR%" bw.ac.bac.banking.view.BankingApplication
pause

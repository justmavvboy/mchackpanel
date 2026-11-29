@echo off
setlocal
title Eclipse Client - Build
echo Checking Java...
java -version
if errorlevel 1 (
  echo Java 25 or newer is required.
  pause
  exit /b 1
)
echo.
echo Building Eclipse Client...
gradle --no-daemon clean build
if errorlevel 1 (
  echo.
  echo BUILD FAILED. Read the Gradle error above.
  pause
  exit /b 1
)
echo.
echo BUILD SUCCESSFUL.
echo JAR output: build\libs\
pause

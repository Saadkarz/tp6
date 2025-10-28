@echo off
echo ========================================
echo Student Management Application - Run Script
echo ========================================
echo.
echo Options:
echo 1. Run Application
echo 2. Run Tests
echo 3. Run Tests and Application
echo.

set /p choice="Enter your choice (1-3): "

if "%choice%"=="1" goto run_app
if "%choice%"=="2" goto run_tests
if "%choice%"=="3" goto run_both
goto end

:run_app
echo.
echo Starting Spring Boot Application...
call mvnw.cmd spring-boot:run
goto end

:run_tests
echo.
echo Running Unit Tests...
call mvnw.cmd test
goto end

:run_both
echo.
echo Running Tests First...
call mvnw.cmd test
if %ERRORLEVEL% EQU 0 (
    echo.
    echo Tests passed! Starting Application...
    call mvnw.cmd spring-boot:run
) else (
    echo.
    echo Tests failed! Application will not start.
)
goto end

:end
echo.
pause


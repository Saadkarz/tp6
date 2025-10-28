@echo off
echo ========================================
echo Verifying Project Compilation
echo ========================================
echo.

cd /d "%~dp0"

echo Step 1: Cleaning project...
call mvnw.cmd clean

echo.
echo Step 2: Compiling main sources...
call mvnw.cmd compile
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Main sources failed to compile!
    pause
    exit /b 1
)

echo.
echo Step 3: Compiling test sources...
call mvnw.cmd test-compile
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Test sources failed to compile!
    pause
    exit /b 1
)

echo.
echo ========================================
echo SUCCESS: All sources compiled successfully!
echo ========================================
echo.
echo The compilation error you see in the IDE is likely
echo an indexing issue. Please reload your Maven project:
echo.
echo IntelliJ: Right-click project ^> Maven ^> Reload Project
echo Eclipse: Right-click project ^> Maven ^> Update Project
echo.
pause


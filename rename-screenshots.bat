@echo off
echo ========================================
echo Renommer les captures d'ecran
echo ========================================
echo.
echo Ce script va vous aider a renommer vos captures d'ecran
echo pour qu'elles correspondent aux noms attendus dans le README.
echo.

cd /d "%~dp0screenshots"

echo Fichiers actuels dans le dossier screenshots:
dir /b *.png
echo.
echo ========================================
echo.
echo Noms attendus:
echo   1. test-results.png (Resultat des tests unitaires)
echo   2. postman-post.png (Requete POST dans Postman)
echo   3. postman-get.png (Requete GET dans Postman)
echo   4. postman-delete.png (Requete DELETE dans Postman)
echo.
echo ========================================
echo.
echo Voulez-vous renommer automatiquement les fichiers?
echo (Les fichiers seront renommes dans l'ordre alphabetique)
echo.
set /p choice="Tapez 'oui' pour continuer ou 'non' pour annuler: "

if /i "%choice%" NEQ "oui" (
    echo Operation annulee.
    pause
    exit /b
)

echo.
echo Renommage en cours...
echo.

:: Compter le nombre de fichiers PNG
set count=0
for %%f in (*.png) do set /a count+=1

if %count% LSS 4 (
    echo ATTENTION: Seulement %count% fichier(s) PNG trouve(s).
    echo Vous avez besoin de 4 captures d'ecran.
    pause
    exit /b
)

:: Renommer les fichiers (à ajuster selon vos besoins)
echo Suggestion: Renommez manuellement vos fichiers selon leur contenu:
echo.
echo Si votre fichier contient:
echo   - Le resultat des tests Maven ^-^> renommez-le en: test-results.png
echo   - Une requete POST dans Postman ^-^> renommez-le en: postman-post.png
echo   - Une requete GET dans Postman ^-^> renommez-le en: postman-get.png
echo   - Une requete DELETE dans Postman ^-^> renommez-le en: postman-delete.png
echo.
echo Renommage manuel recommande pour assurer la correspondance correcte!
echo.

pause


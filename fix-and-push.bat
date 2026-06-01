@echo off
cd /d "%~dp0"
echo Removing corrupted .git folder...
rmdir /s /q .git
echo Initializing fresh git repo...
git init -b main
git config user.email "annanoelwenballew@gmail.com"
git config user.name "Annanoel3"
git remote add origin https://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@github.com/Annanoel3/nope.git
git add -A
git commit -m "Initial scaffold: Nope Android app"
git push -u origin main --force
echo.
echo Done! Check https://github.com/Annanoel3/nope
pause

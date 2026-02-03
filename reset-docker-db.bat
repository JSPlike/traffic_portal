@echo off
cd /d "%~dp0"
REM 비밀번호 불일치(28P01) 시: Docker PG 볼륨 초기화 후 postgres/postgres로 재생성
echo Stopping and removing containers + volumes...
call docker compose down -v
echo Starting PostgreSQL (postgres/postgres, DB: portal)...
call docker compose up -d
echo Wait 3 sec for Postgres to be ready...
timeout /t 3 /nobreak >nul
echo Done. Run run-docker.bat to start the app.
pause

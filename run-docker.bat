@echo off
cd /d "%~dp0"
set SPRING_DATASOURCE_USERNAME=postgres
set SPRING_DATASOURCE_PASSWORD=postgres

if "%~1"=="reset" (
  echo [run-docker] Resetting PostgreSQL...
  call docker compose down -v
  call docker compose up -d
  echo [run-docker] Waiting 10 sec...
  timeout /t 10 /nobreak >nul
  echo [run-docker] Starting app...
) else (
  echo [run-docker] If password error: run-docker.bat reset
)

call gradlew.bat :portal-api:bootRun --args="--spring.profiles.active=docker --spring.datasource.username=postgres --spring.datasource.password=postgres"

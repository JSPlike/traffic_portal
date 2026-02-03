@echo off
REM PostgreSQL 컨테이너에 "portal" DB가 없을 때 한 번 실행
REM "already exists" 나와도 정상 — 그때는 run-docker.bat만 실행하면 됨
docker exec portal-postgres psql -U postgres -c "CREATE DATABASE portal;"
echo.
echo Done. If you see "already exists", ignore it. Then run run-docker.bat
pause

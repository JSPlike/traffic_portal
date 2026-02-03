@echo off
REM H2 메모리 DB로 실행 (PostgreSQL 불필요). http://localhost:8080, H2 콘솔: /h2-console
call gradlew.bat :portal-api:bootRun --args="--spring.profiles.active=local"

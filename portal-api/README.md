# Portal API Module
# 웹 진입점: Controller, Web 설정, 애플리케이션 실행
# 의존: portal-core, portal-infra, portal-common

## 포털 웹 화면 (테스트용)

- **홈**: `http://localhost:8080/` 또는 `http://localhost:8080/portal/home`
- **샘플**: `http://localhost:8080/portal/sample`
- 메뉴에서 API 샘플 목록(/api/samples) 링크로 이동 가능

---

## PostgreSQL (Docker)로 실행

1. 프로젝트 루트에서 PostgreSQL 컨테이너 실행:
   ```bash
   docker compose up -d
   ```
2. 앱 실행 (짧은 명령):
   ```bash
   .\run-docker.bat
   ```
   또는 Gradle 직접 호출:
   ```bash
   .\gradlew.bat :portal-api:bootRun --args="--spring.profiles.active=docker"
   ```
3. DB 접속 정보 (기본값): host=localhost, port=5432, db=portal, user=**postgres**, password=**postgres**

4. **인증 오류(AuthException)가 나면**:
   - 터미널에서 실행 시: `.\run-docker.bat` (계정 postgres/postgres 강제)
   - IntelliJ에서 실행 시: Run Configuration → Environment variables 에  
     `SPRING_DATASOURCE_USERNAME=postgres`, `SPRING_DATASOURCE_PASSWORD=postgres` 추가  
     (또는 `DB_USER`/`SPRING_DATASOURCE_USERNAME` 이 `portal` 로 되어 있으면 제거)
   - DB 볼륨 초기화 (한 번만):
     ```powershell
     docker compose down -v
     docker compose up -d
     ```
   - 설정 변경 후에는: `.\gradlew.bat clean` 후 다시 실행

---

적용 요약
1. 캐시 추상화
CacheConfig: @EnableCaching + Caffeine CacheManager (최대 1000, 10분 만료)
SampleService: @Cacheable(조회), @CacheEvict(생성/수정/삭제)로 캐시 사용

2. 데이터 일관성
트랜잭션: SampleService에 @Transactional (readOnly/쓰기 구분)
낙관적 락: SampleEntity에 @Version
검증: SampleController에 @Validated + @NotBlank, @Size

3. Rate Limiting (부하 분산)
Bucket4j 기반 RateLimitFilter: /api/*에만 적용, /actuator 제외
application.yml: app.rate-limit.requests-per-second: 100, burst-capacity: 200
초과 시 429 Too Many Requests 반환

4. Spring Data JPA
의존성: spring-boot-starter-data-jpa + H2 (인메모리)
SampleEntity: JPA 엔티티 + @Version
SampleRepository: JpaRepository 확장
application.yml: HikariCP, JPA, open-in-view: false

5. Spring Boot Actuator
의존성: spring-boot-starter-actuator
노출: health, info, metrics, prometheus
헬스: management.health.probes.enabled: true (liveness/readiness)

6. Lombok
의존성: lombok (compileOnly + annotationProcessor)
SampleEntity: @Getter, @Setter, @Builder, @NoArgsConstructor, @AllArgsConstructor

7. 대용량 트래픽 대비
Tomcat: threads.max: 200, max-connections: 10000
HikariCP: maximum-pool-size: 20
JPA: default_batch_fetch_size: 100
Actuator: liveness/readiness로 오케스트레이션 대비
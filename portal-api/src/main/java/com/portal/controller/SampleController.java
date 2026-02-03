package com.portal.controller;

import com.portal.core.service.SampleService;
import com.portal.infra.entity.SampleEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 샘플 API (Rate Limit 적용: /api/*)
 * 2. 데이터 일관성: @Validated
 */
@RestController
@RequestMapping("/api/samples")
@Validated
public class SampleController {

    private final SampleService sampleService;

    public SampleController(SampleService sampleService) {
        this.sampleService = sampleService;
    }

    @GetMapping
    public List<SampleEntity> list() {
        return sampleService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SampleEntity> get(@PathVariable Long id) {
        return sampleService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SampleEntity> create(
            @RequestParam @NotBlank @Size(max = 255) String name,
            @RequestParam(required = false) @Size(max = 1000) String description
    ) {
        SampleEntity created = sampleService.create(name, description != null ? description : "");
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SampleEntity> update(
            @PathVariable Long id,
            @RequestParam @NotBlank @Size(max = 255) String name,
            @RequestParam(required = false) @Size(max = 1000) String description
    ) {
        return sampleService.update(id, name, description != null ? description : "")
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sampleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 5. Actuator 헬스 대신 간단 헬스 (실제로는 /actuator/health 사용)
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "portal-api");
    }
}

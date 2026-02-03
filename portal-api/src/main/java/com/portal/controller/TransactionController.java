package com.portal.controller;

import com.portal.core.service.TransactionService;
import com.portal.infra.entity.TransactionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 트랜잭션 API (메인 실시간 대시보드 연동)
 */
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/recent")
    public List<TransactionEntity> recent(
            @RequestParam(defaultValue = "200") int size) {
        return transactionService.getRecentTransactions(size);
    }

    /** 테스트용: 샘플 트랜잭션 N건 생성 */
    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> generate(
            @RequestParam(defaultValue = "100") int count) {
        int created = transactionService.generateSampleTransactions(count);
        return ResponseEntity.ok(Map.of("created", created));
    }
}

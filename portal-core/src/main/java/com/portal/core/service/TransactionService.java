package com.portal.core.service;

import com.portal.infra.entity.TransactionEntity;
import com.portal.infra.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * 트랜잭션 조회/생성 (실시간 대용량 조회)
 */
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    private static final int DEFAULT_RECENT_SIZE = 200;

    @Transactional(readOnly = true)
    public List<TransactionEntity> getRecentTransactions(int size) {
        if (size <= 0 || size > 1000) size = DEFAULT_RECENT_SIZE;
        return transactionRepository.findByOrderByCreatedAtDesc(PageRequest.of(0, size));
    }

    /** 테스트/데모용 트랜잭션 일괄 생성 */
    @Transactional
    public int generateSampleTransactions(int count) {
        String[] types = { "PAYMENT", "TRANSFER", "REFUND" };
        String[] statuses = { "SUCCESS", "PENDING", "FAILED" };
        int created = 0;
        for (int i = 0; i < count; i++) {
            TransactionEntity tx = TransactionEntity.builder()
                .txId("TX-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16))
                .type(types[i % types.length])
                .amount(BigDecimal.valueOf(1000 + (i % 100) * 100))
                .currency("KRW")
                .status(statuses[i % statuses.length])
                .customerRef("CUST-" + (1000 + i))
                .createdAt(Instant.now())
                .build();
            transactionRepository.save(tx);
            created++;
        }
        return created;
    }
}

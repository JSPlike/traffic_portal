package com.portal.core.service;

import com.portal.infra.entity.SampleEntity;
import com.portal.infra.entity.TransactionEntity;
import com.portal.infra.repository.SampleRepository;
import com.portal.infra.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 전체 검색 서비스 (샘플 + 트랜잭션, 페이지네이션 지원)
 */
@Service
@RequiredArgsConstructor
public class SearchService {

    private final SampleRepository sampleRepository;
    private final TransactionRepository transactionRepository;

    @Transactional(readOnly = true)
    public Page<SampleEntity> searchSamples(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return org.springframework.data.domain.Page.empty(pageable);
        }
        String k = keyword.trim();
        return sampleRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(k, k, pageable);
    }

    @Transactional(readOnly = true)
    public Page<TransactionEntity> searchTransactions(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return org.springframework.data.domain.Page.empty(pageable);
        }
        String k = keyword.trim();
        return transactionRepository.findByTxIdContainingIgnoreCaseOrCustomerRefContainingIgnoreCaseOrderByCreatedAtDesc(
            k, k, pageable);
    }
}

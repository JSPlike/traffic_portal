package com.portal.infra.repository;

import com.portal.infra.entity.TransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 트랜잭션 로그 리포지토리 (최신순 대량 조회)
 */
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    List<TransactionEntity> findByOrderByCreatedAtDesc(Pageable pageable);

    List<TransactionEntity> findByStatusOrderByCreatedAtDesc(String status, Pageable pageable);

    Page<TransactionEntity> findByTxIdContainingIgnoreCaseOrCustomerRefContainingIgnoreCaseOrderByCreatedAtDesc(
        String txId, String customerRef, Pageable pageable);
}

package com.portal.infra.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * 트랜잭션 로그 엔티티 (실시간 대용량 조회용)
 */
@Entity
@Table(name = "transaction_log", indexes = {
    @Index(name = "idx_tx_created_at", columnList = "created_at"),
    @Index(name = "idx_tx_status", columnList = "status"),
    @Index(name = "idx_tx_tx_id", columnList = "tx_id", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 거래 고유 번호 */
    @Column(name = "tx_id", nullable = false, unique = true, length = 64)
    private String txId;

    /** 구분: PAYMENT, TRANSFER, REFUND 등 */
    @Column(nullable = false, length = 32)
    private String type;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(length = 8)
    private String currency;

    /** SUCCESS, PENDING, FAILED */
    @Column(nullable = false, length = 16)
    private String status;

    @Column(name = "customer_ref", length = 255)
    private String customerRef;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) createdAt = Instant.now();
        if (currency == null) currency = "KRW";
    }
}

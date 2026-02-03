package com.portal.infra.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

/**
 * JPA 샘플 엔티티 (infra: 영속성 계층)
 */
@Entity
@Table(name = "sample_entity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SampleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 1000)
    private String description;

    @Version
    private Long version;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    void prePersist() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    void preUpdate() {
        updatedAt = Instant.now();
    }
}

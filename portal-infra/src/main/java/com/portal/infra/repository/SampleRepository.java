package com.portal.infra.repository;

import com.portal.infra.entity.SampleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * JPA 샘플 리포지토리 (infra: 영속성 계층)
 */
public interface SampleRepository extends JpaRepository<SampleEntity, Long> {

    List<SampleEntity> findByNameContainingIgnoreCase(String name);

    List<SampleEntity> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);

    Page<SampleEntity> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description, Pageable pageable);

    Optional<SampleEntity> findByName(String name);
}

package com.portal.core.service;

import com.portal.common.CacheNames;
import com.portal.infra.entity.SampleEntity;
import com.portal.infra.repository.SampleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 샘플 비즈니스 로직 (core: 도메인/서비스 계층)
 */
@Service
public class SampleService {

    private static final Logger log = LoggerFactory.getLogger(SampleService.class);
    private final SampleRepository sampleRepository;

    public SampleService(SampleRepository sampleRepository) {
        this.sampleRepository = sampleRepository;
    }

    @Transactional(readOnly = true)
    @Cacheable(value = CacheNames.SAMPLE, key = "#id")
    public Optional<SampleEntity> findById(Long id) {
        log.debug("조회 findById id={}", id);
        return sampleRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<SampleEntity> findAll() {
        log.debug("조회 findAll");
        return sampleRepository.findAll();
    }

    @Transactional
    @CacheEvict(value = CacheNames.SAMPLE, key = "#result.id")
    public SampleEntity create(String name, String description) {
        log.debug("저장 create name={} description={}", name, description);
        SampleEntity entity = SampleEntity.builder()
                .name(name)
                .description(description)
                .build();
        SampleEntity saved = sampleRepository.save(entity);
        log.debug("저장 완료 id={}", saved.getId());
        return saved;
    }

    @Transactional
    @CacheEvict(value = CacheNames.SAMPLE, key = "#id")
    public Optional<SampleEntity> update(Long id, String name, String description) {
        log.debug("수정 update id={} name={}", id, name);
        return sampleRepository.findById(id)
                .map(e -> {
                    e.setName(name);
                    e.setDescription(description);
                    SampleEntity updated = sampleRepository.save(e);
                    log.debug("수정 완료 id={}", id);
                    return updated;
                });
    }

    @Transactional
    @CacheEvict(value = CacheNames.SAMPLE, key = "#id")
    public void deleteById(Long id) {
        log.debug("삭제 deleteById id={}", id);
        sampleRepository.deleteById(id);
    }
}

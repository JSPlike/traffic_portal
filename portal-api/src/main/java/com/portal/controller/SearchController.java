package com.portal.controller;

import com.portal.core.service.SearchService;
import com.portal.infra.entity.SampleEntity;
import com.portal.infra.entity.TransactionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 전체 검색 API (웹 검색창 연동, 페이지네이션 지원)
 */
@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private static final int DEFAULT_SIZE = 10;
    private static final int MAX_SIZE = 100;

    private final SearchService searchService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> search(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int samplePage,
            @RequestParam(defaultValue = "10") int sampleSize,
            @RequestParam(defaultValue = "0") int txPage,
            @RequestParam(defaultValue = "10") int txSize) {

        int safeSampleSize = Math.min(Math.max(1, sampleSize), MAX_SIZE);
        int safeTxSize = Math.min(Math.max(1, txSize), MAX_SIZE);
        Pageable samplePageable = PageRequest.of(Math.max(0, samplePage), safeSampleSize);
        Pageable txPageable = PageRequest.of(Math.max(0, txPage), safeTxSize);

        if (q == null || q.isBlank()) {
            return ResponseEntity.ok(emptyPaginatedResponse(samplePageable, txPageable));
        }

        Page<SampleEntity> samples = searchService.searchSamples(q, samplePageable);
        Page<TransactionEntity> transactions = searchService.searchTransactions(q, txPageable);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("samples", toPageMap(samples));
        body.put("transactions", toPageMap(transactions));
        return ResponseEntity.ok(body);
    }

    private static Map<String, Object> emptyPaginatedResponse(Pageable samplePageable, Pageable txPageable) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("samples", toPageMap(Page.empty(samplePageable)));
        body.put("transactions", toPageMap(Page.empty(txPageable)));
        return body;
    }

    private static Map<String, Object> toPageMap(Page<?> page) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("content", page.getContent());
        map.put("totalElements", page.getTotalElements());
        map.put("totalPages", page.getTotalPages());
        map.put("number", page.getNumber());
        map.put("size", page.getSize());
        map.put("first", page.isFirst());
        map.put("last", page.isLast());
        return map;
    }
}

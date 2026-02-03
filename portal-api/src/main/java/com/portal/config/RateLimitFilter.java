package com.portal.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
/**
 * 3. 대용량 트랜잭션 보호: Rate Limiting (Bucket4j)
 */
@Order(1)
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimitProperties properties;
    private volatile Bucket globalBucket;

    public RateLimitFilter(RateLimitProperties properties) {
        this.properties = properties;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return !properties.isEnabled() || path.startsWith("/actuator");
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        if (!properties.isEnabled()) {
            filterChain.doFilter(request, response);
            return;
        }

        Bucket bucket = getOrCreateBucket(request);
        if (bucket.tryConsume(1)) {
            filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("{\"error\":\"Too Many Requests\"}");
        }
    }

    private Bucket getOrCreateBucket(HttpServletRequest request) {
        if (globalBucket == null) {
            Bandwidth limit = Bandwidth.classic(
                    properties.getBurstCapacity(),
                    Refill.greedy(properties.getRequestsPerSecond(), Duration.ofSeconds(1))
            );
            globalBucket = Bucket.builder().addLimit(limit).build();
        }
        return globalBucket;
    }
}

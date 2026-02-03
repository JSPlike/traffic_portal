package com.portal.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

import java.io.IOException;

/**
 * Rate Limit 필터 등록 및 설정 속성 바인딩
 */
@Configuration
@EnableConfigurationProperties(RateLimitProperties.class)
public class WebMvcConfig {

    /** /api/samples/ 요청을 /api/samples 로 보이게 해서 매칭 (Spring 6에서 setUseTrailingSlashMatch 제거됨) */
    @Bean
    public FilterRegistrationBean<Filter> trailingSlashRedirectFilter() {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new Filter() {
            @Override
            public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
                    throws IOException, ServletException {
                HttpServletRequest req = (HttpServletRequest) request;
                String uri = req.getRequestURI();
                if (uri.length() > 1 && uri.endsWith("/")) {
                    req = new HttpServletRequestWrapper(req) {
                        @Override
                        public String getRequestURI() {
                            return uri.substring(0, uri.length() - 1);
                        }
                    };
                }
                chain.doFilter(req, response);
            }
        });
        registration.addUrlPatterns("/api/*");
        registration.setOrder(0);
        return registration;
    }

    @Bean
    public FilterRegistrationBean<RateLimitFilter> rateLimitFilterRegistration(RateLimitProperties properties) {
        FilterRegistrationBean<RateLimitFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new RateLimitFilter(properties));
        registration.addUrlPatterns("/api/*");
        registration.setOrder(1);
        return registration;
    }
}

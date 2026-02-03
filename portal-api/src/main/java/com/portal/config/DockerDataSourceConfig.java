package com.portal.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * docker / dev 프로파일: DataSource에 postgres/postgres 강제 적용.
 * 환경변수(SPRING_DATASOURCE_PASSWORD 등) 덮어쓰기로 인한 28P01 방지.
 */
@Configuration
@Profile({ "docker", "dev" })
public class DockerDataSourceConfig {

    @Bean
    public static BeanPostProcessor forcePostgresCredentials() {
        return new BeanPostProcessor() {
            @Override
            public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
                if ("dataSource".equals(beanName) && bean instanceof HikariDataSource hikari) {
                    hikari.setUsername("postgres");
                    hikari.setPassword("postgres");
                }
                return bean;
            }
        };
    }
}

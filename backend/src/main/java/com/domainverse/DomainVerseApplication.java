package com.domainverse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class DomainVerseApplication {

    public static void main(String[] args) {
        SpringApplication.run(DomainVerseApplication.class, args);
    }
}

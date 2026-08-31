package com.domainverse.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * API documentation configuration placeholder.
 * When springdoc-openapi is added to pom.xml, this enables /swagger-ui.html
 */
@Configuration
public class OpenApiConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Redirect root API docs path if needed in future
    }

    @Bean
    public String apiVersion() {
        return "1.0.0";
    }

    @Bean
    public String apiTitle() {
        return "DomainVerse Multi-Domain Platform API";
    }

    @Bean
    public String apiDescription() {
        return "Enterprise REST API covering FinTech, Healthcare, Cybersecurity, "
                + "Networking, Embedded Systems, Logistics, Education, Agriculture, "
                + "LegalTech, InsurTech and PropTech modules.";
    }
}

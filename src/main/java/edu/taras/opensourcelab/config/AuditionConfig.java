package edu.taras.opensourcelab.config;

/**
 * @author taras
 * @version 1.0
 * @project open-source-lab
 * @class AuditionConfig
 * @since 31.05.2026
 */


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongoAuditing
public class AuditionConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return new AuditorAwareImpl();
    }
}

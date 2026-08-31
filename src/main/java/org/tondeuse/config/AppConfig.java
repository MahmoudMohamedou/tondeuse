package org.tondeuse.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.tondeuse.repository.TondeuseRepository;
import org.tondeuse.service.TondeuseService;

@Configuration
public class AppConfig {
    @Bean
    public TondeuseService getTondeuseService(TondeuseRepository repo) {
        return new TondeuseService(repo);
    }
}

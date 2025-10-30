package com.farm.config;

import com.farm.entity.User;
import com.farm.entity.enums.UserRole;
import com.farm.repository.UserRepository;
import com.farm.util.ReferenceGenerator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seedAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setReferenceNo(ReferenceGenerator.generate("USER"));
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("ChangeMe@123"));
                admin.setFullName("System Administrator");
                admin.setEmail("admin@goatfarm.local");
                admin.setRoles(Set.of(UserRole.ADMIN));
                admin.setActive(true);
                userRepository.save(admin);
                log.info("Created default admin user with username 'admin'");
            }
        };
    }
}

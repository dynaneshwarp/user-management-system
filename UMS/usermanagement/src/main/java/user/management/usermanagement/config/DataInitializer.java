package user.management.usermanagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import user.management.usermanagement.entity.Role;
import user.management.usermanagement.entity.User;
import user.management.usermanagement.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                // Admin User
                User admin = new User();
                admin.setName("Admin User");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);
                userRepository.save(admin);

                // Normal User
                User normal = new User();
                normal.setName("Normal User");
                normal.setEmail("user@example.com");
                normal.setPassword(passwordEncoder.encode("user123"));
                normal.setRole(Role.ROLE_USER);
                userRepository.save(normal);
            }
        };
    }
}

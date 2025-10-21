package com.example.rbac.config;
import com.example.rbac.model.User;
import com.example.rbac.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;
@Configuration
public class DataLoader {

    @Bean CommandLineRunner initData(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new User(null, "admin", encoder.encode("admin123"), Set.of("ROLE_ADMIN")));
                repo.save(new User(null, "user", encoder.encode("user123"), Set.of("ROLE_USER")));
            }
        };
    }
}
package com.example.manage_income_expense.configuration;

import com.example.manage_income_expense.entity.User;
import com.example.manage_income_expense.enums.Role;
import com.example.manage_income_expense.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.Timestamp;
import java.util.HashSet;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Configuration
@Slf4j
public class AppInitConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository) {
            return args -> {
                if(userRepository.findByUsername("admin").isEmpty()) {
                    var roles = new HashSet<Role>();
                    roles.add(Role.ADMIN);

                   User user = User.builder()
                           .username("admin")
                           .password(passwordEncoder.encode("admin"))
                           .email("khanhtannguyentran21107991@gmail.com")
                           .roles(roles)
                            .build();

                   userRepository.save(user);
                   log.warn("admin user has been created!");
                }

            };
    }
}

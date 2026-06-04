package com.rikkeiedu.ss18_b2.config;

import com.rikkeiedu.ss18_b2.entity.Role;
import com.rikkeiedu.ss18_b2.entity.User;
import com.rikkeiedu.ss18_b2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {

        if (userRepository.count() == 0) {

            userRepository.save(
                    User.builder()
                            .username("admin")
                            .password(
                                    encoder.encode("123456")
                            )
                            .role(Role.ROLE_ADMIN)
                            .build()
            );

            userRepository.save(
                    User.builder()
                            .username("staff")
                            .password(
                                    encoder.encode("123456")
                            )
                            .role(Role.ROLE_STAFF)
                            .build()
            );

            userRepository.save(
                    User.builder()
                            .username("customer")
                            .password(
                                    encoder.encode("123456")
                            )
                            .role(Role.ROLE_CUSTOMER)
                            .build()
            );
        }
    }
}
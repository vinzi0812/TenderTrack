package com.tendertrack.config;

import com.tendertrack.entity.AppUser;
import com.tendertrack.entity.UserRole;
import com.tendertrack.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap.admin.username:admin}")
    private String adminUsername;

    @Value("${app.bootstrap.admin.password:admin123}")
    private String adminPassword;

    @Value("${app.bootstrap.user.username:user}")
    private String defaultUserUsername;

    @Value("${app.bootstrap.user.password:user123}")
    private String defaultUserPassword;

    public DataInitializer(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createUserIfMissing(adminUsername, adminPassword, UserRole.ADMIN);
        createUserIfMissing(defaultUserUsername, defaultUserPassword, UserRole.USER);
    }

    private void createUserIfMissing(String username, String rawPassword, UserRole role) {
        if (appUserRepository.findByUsername(username).isPresent()) {
            return;
        }

        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        appUserRepository.save(user);
    }
}


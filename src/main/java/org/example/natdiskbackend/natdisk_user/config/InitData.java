package org.example.natdiskbackend.natdisk_user.config;

import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.example.natdiskbackend.natdisk_user.model.Role;
import org.example.natdiskbackend.natdisk_user.repository.NatdiskUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class InitData implements CommandLineRunner {
    private String username;
    private String password;
    private NatdiskUserRepository natdiskUserRepository;
    private PasswordEncoder passwordEncoder;

    public InitData(
            NatdiskUserRepository natdiskUserRepository,
            @Value("${init.username}") String username,
            @Value("${init.password}") String password,
            PasswordEncoder passwordEncoder
    ) {
        this.natdiskUserRepository = natdiskUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.username = username;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (!natdiskUserRepository.existsNatdiskUserByUsername(username)) {
            String hashedPassword = passwordEncoder.encode(password);
            natdiskUserRepository.save(new NatdiskUser(username, hashedPassword, Role.ADMIN));
        }
    }
}

package org.example.natdiskbackend.natdisk_user.config;

import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.example.natdiskbackend.natdisk_user.model.Role;
import org.example.natdiskbackend.natdisk_user.repository.NatdiskUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.LOWEST_PRECEDENCE)
public class InitData implements CommandLineRunner {
    private String username;
    private String password;
    private NatdiskUserRepository natdiskUserRepository;

    public InitData(
            NatdiskUserRepository natdiskUserRepository,
            @Value("${init.username}") String username,
            @Value("${init.password}") String password
    ) {
        this.natdiskUserRepository = natdiskUserRepository;
        this.username = username;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        natdiskUserRepository.save(new NatdiskUser(username, password, Role.ADMIN));
    }
}

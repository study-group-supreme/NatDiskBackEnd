package org.example.natdiskbackend.natdisk_user.service;

import org.example.natdiskbackend.exception.UsernameAlreadyExistsException;
import org.example.natdiskbackend.natdisk_user.dto.RegisterRequest;
import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.example.natdiskbackend.natdisk_user.model.Role;
import org.example.natdiskbackend.natdisk_user.repository.NatdiskUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class AuthService {
    private NatdiskUserRepository natdiskUserRepository;
    private PasswordEncoder passwordEncoder;

    public AuthService(NatdiskUserRepository natdiskUserRepository, PasswordEncoder passwordEncoder) {
        this.natdiskUserRepository = natdiskUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegisterRequest request){
        String username = request.username().trim().toLowerCase(Locale.ROOT);

        if(natdiskUserRepository.existsNatdiskUserByUsername(username)){
            throw new UsernameAlreadyExistsException("Username already exists");
        }
        String hashedPassword = passwordEncoder.encode(request.password());
        natdiskUserRepository.save(new NatdiskUser(username, hashedPassword, Role.USER));
    }

}

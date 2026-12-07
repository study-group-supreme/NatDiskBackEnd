package org.example.natdiskbackend.natdisk_user.service;

import org.example.natdiskbackend.exception.UsernameAlreadyExistsException;
import org.example.natdiskbackend.natdisk_user.dto.LoginRequest;
import org.example.natdiskbackend.natdisk_user.dto.RegisterRequest;
import org.example.natdiskbackend.natdisk_user.dto.TokenResponse;
import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.example.natdiskbackend.natdisk_user.model.Role;
import org.example.natdiskbackend.natdisk_user.repository.NatdiskUserRepository;
import org.example.natdiskbackend.natdisk_user.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class AuthService {
    private final NatdiskUserRepository natdiskUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(NatdiskUserRepository natdiskUserRepository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.natdiskUserRepository = natdiskUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public void register(RegisterRequest request){
        String username = normalizeUsername(request.username());

        if(natdiskUserRepository.existsNatdiskUserByUsername(username)){
            throw new UsernameAlreadyExistsException("Username already exists");
        }
        String hashedPassword = passwordEncoder.encode(request.password());
        natdiskUserRepository.save(new NatdiskUser(username, hashedPassword, Role.USER));
    }

    public TokenResponse login(LoginRequest request){
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        normalizeUsername(request.username()), request.password()));
        String token = jwtService.generateToken(authentication);
        return new TokenResponse(token, "Bearer", jwtService.expiresInSeconds());
    }



    //Helper method to normalize usernames, to make sure there are fewer inconsistencies
    private String normalizeUsername(String username){
        return username.trim().toLowerCase(Locale.ROOT);
    }

}

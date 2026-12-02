package org.example.natdiskbackend.natdisk_user.security;

import org.example.natdiskbackend.natdisk_user.model.NatdiskUser;
import org.example.natdiskbackend.natdisk_user.repository.NatdiskUserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class NatdiskUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private NatdiskUserRepository natdiskUserRepository;

    public NatdiskUserDetailsService(NatdiskUserRepository natdiskUserRepository){
        this.natdiskUserRepository = natdiskUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        NatdiskUser natdiskUser = natdiskUserRepository.findNatdiskUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.withUsername(natdiskUser.getUsername())
                .password(natdiskUser.getPassword())
                .roles(natdiskUser.getRole().toString())
                .build();
    }
}

package com.example.Secure_E_Commerce_Backend_System.Security.User;


import com.example.Secure_E_Commerce_Backend_System.Model.User;
import com.example.Secure_E_Commerce_Backend_System.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ShopUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = Optional.ofNullable(userRepository.findAllByEmail(email))
                .orElseThrow(()-> new UsernameNotFoundException("User not found "));
        return ShopUserDetails.buildUserDetails(user);
    }
}
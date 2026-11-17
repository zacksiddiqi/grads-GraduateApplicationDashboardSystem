package com.capstoneProject.grads.security;

import com.capstoneProject.grads.entity.AppUser;
import com.capstoneProject.grads.repository.AppUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;



@Service
public class LoginUserDetailsService implements UserDetailsService {
    private final AppUserRepository appUserRepository;

    public LoginUserDetailsService(AppUserRepository appUserRepository){
        this.appUserRepository = appUserRepository;
    }

    //finds the app username given the email then returns the users stored has and role
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        AppUser user = appUserRepository.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("No account found under " + email));

        return User.withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .roles(user.getRole())
                .build();
    }

}

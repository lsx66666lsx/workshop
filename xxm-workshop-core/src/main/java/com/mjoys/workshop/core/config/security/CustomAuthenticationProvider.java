package com.mjoys.workshop.core.config.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Objects;

import java.util.HashMap;

@Slf4j
//@Component
public class CustomAuthenticationProvider extends DaoAuthenticationProvider {

/*    @Autowired
    private UserDetailsService userDetailsService;
    @Resource
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        this.setUserDetailsService(userDetailsService);
        this.setPasswordEncoder(passwordEncoder);
    }*/
    //Service注入

    @Override
    protected void additionalAuthenticationChecks(UserDetails userDetails, UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
        super.additionalAuthenticationChecks(userDetails, authentication);

//        String encPass = authentication.getCredentials().toString();
//        String[] encPassSplit = encPass.split("\\|sp\\|");
//        if (encPassSplit.length == 3) {
//            MjoysUser mjoysUser = (MjoysUser) userDetails;
//            String rawPass = mjoysUser.getPassword();
//            if (Objects.equals(encPassSplit[0], rawPass)) {
//                return;
//            }
//        }
    }
}

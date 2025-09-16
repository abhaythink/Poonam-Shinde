package com.Service;

import com.Entity.SecureUser;
import com.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    UserRepository userresp;

    //    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        SecureUser user = userresp.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User Not Found:" + username));
//
//        //convert role to spring authority
//        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole());
//
//
//        //return spring securoty user
//        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), Collections.singleton(authority)
//        );
// }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SecureUser user = userresp.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found: " + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())   // no need to prepend "ROLE_"
                .build();
    }

}

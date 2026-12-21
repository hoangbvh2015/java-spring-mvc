package com.sowhat.shopacc.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// import com.sowhat.shopacc.domain.User;


@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

     @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated method stub
        com.sowhat.shopacc.domain.User user = this.userService.getUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        return new CustomUserDetails(user);
        //   String roleName = "ROLE_" + user.getRole().getName();

        // return new User(
        //     user.getEmail(),
        //     user.getPassword(),
        //     java.util.Collections.singletonList(new SimpleGrantedAuthority(roleName))
        // );
    }
}

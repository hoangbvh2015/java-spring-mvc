package com.sowhat.shopacc.service;

public class CustomUserDetails extends org.springframework.security.core.userdetails.User {
    private final com.sowhat.shopacc.domain.User user;
    private String fullName;

    public CustomUserDetails(com.sowhat.shopacc.domain.User user) {
        super(user.getEmail(), user.getPassword(), java.util.Collections.singletonList(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + user.getRole().getName())));
        this.user = user;
        this.fullName = user.getFullName();
    }

    public com.sowhat.shopacc.domain.User getUser() {
        return user;
    }

    public String getFullName() {
        return fullName;
    }
}

package com.sowhat.shopacc.controllers.login;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LogInController {

    @GetMapping("/login")
    public String login(HttpServletRequest request) {
        return "client/login/index";
    }
}

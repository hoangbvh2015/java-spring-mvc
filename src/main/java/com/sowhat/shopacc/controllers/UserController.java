package com.sowhat.shopacc.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.sowhat.shopacc.services.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import com.sowhat.shopacc.domain.User;

// @RestController 
// public class UserController {

//     private  UserService userService;

//     public UserController(UserService userService) {
//         this.userService = userService;
//     }

//     @GetMapping("")
//     public String getHomePage(){
//         return this.userService.handleHello();
//     }
// }

@Controller
public class UserController {

    // static
    // @RequestMapping("/sowhat")
    // public String getHomePage() {
    // return "sowhat.html";
    // }

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(path = "/admin/user", method = RequestMethod.GET)
    public String getUserPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/create";
    }

    @RequestMapping(path = "/admin/user/create", method = RequestMethod.POST)
    public String createUserAdmin(Model model, @ModelAttribute("newUser") User sowhat ) {
       System.out.println(sowhat);
        return "hello";
    }

    @RequestMapping()
    public String getHomePage(Model model) {
        model.addAttribute("sowhat", this.userService.handleHello());
        return "hello";
    }

}

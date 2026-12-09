package com.sowhat.shopacc.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @RequestMapping(path = "/admin/users", method = RequestMethod.GET)
    public String getUsersPage(Model model) {
        List<User> users = this.userService.getAllUsers();
        System.out.println("123" + users);
        model.addAttribute("users", users);
        return "admin/user/table-users";
    }

    @RequestMapping(path = "/admin/create", method = RequestMethod.GET)
    public String getCreateUserAdminPage(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("title", "Create User");
        return "admin/user/create";
    }

    @RequestMapping(path = "/admin/user/create", method = RequestMethod.POST)
    public RedirectView createUserAdmin(@ModelAttribute("newUser") User user, RedirectAttributes redirectAttributes) {
        final RedirectView redirectView = new RedirectView("/admin/users", true);
        System.out.println(user);
        this.userService.createUser(user);
        return redirectView;
    }

    @GetMapping("/admin/user/{id}")
    public String viewUserDetail(@PathVariable Long id, Model model) {
        model.addAttribute("user", this.userService.getUserById(id));
        return "admin/user/detail";
    }

    @GetMapping("/admin/user/{id}/edit")
    public String editUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", this.userService.getUserById(id));
        return "admin/user/create";
    }

    @RequestMapping()
    public String getHomePage(Model model) {
        return "admin/user/table-users";
    }

}

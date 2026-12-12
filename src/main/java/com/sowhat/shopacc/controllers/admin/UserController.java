package com.sowhat.shopacc.controllers.admin;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.service.UploadService;
import com.sowhat.shopacc.service.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UserController {

    private final UserService userService;
    private final UploadService uploadService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, UploadService uploadService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.uploadService = uploadService;
        this.passwordEncoder = passwordEncoder;
    }

    @RequestMapping(path = "/admin/users", method = RequestMethod.GET)
    public String getUsersPage(Model model) {
        List<User> users = this.userService.getAllUsers();
        System.out.println("123" + users);
        model.addAttribute("users", users);
        return "admin/user/table-users";
    }

    @GetMapping(path = "/admin/create")
    public String getCreateUserAdminPage(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("title", "Create User");
        return "admin/user/create";
    }

    @PostMapping(path = "/admin/user/create")
    public RedirectView createUserAdmin(@ModelAttribute("user") User user,
            @RequestParam("avatarFile") MultipartFile avatarFile, RedirectAttributes redirectAttributes) {
        final RedirectView redirectView = new RedirectView("/admin/users", true);
        System.out.println(user);
        String avatar = this.uploadService.saveFile(avatarFile);
        String password = this.passwordEncoder.encode(user.getPassword());
        user.setAvatar(avatar);
        user.setPassword(password);
        user.setRole(this.userService.getRoleByName(user.getRole().getName()));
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

    @GetMapping("/admin/user/{id}/delete")
    public RedirectView deleteUser(@PathVariable Long id) {
        this.userService.deleteUser(this.userService.getUserById(id));
        final RedirectView redirectView = new RedirectView("/admin/users", true);
        return redirectView;
    }

}

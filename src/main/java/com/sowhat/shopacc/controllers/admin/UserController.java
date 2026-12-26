package com.sowhat.shopacc.controllers.admin;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.service.UploadService;
import com.sowhat.shopacc.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/admin")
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

    @GetMapping("/users")
    public String getUsersPage(Model model) {
        List<User> users = this.userService.getAllUsers();
        System.out.println("123" + users);
        model.addAttribute("users", users);
        return "admin/user/table-users";
    }

    @GetMapping(path = "/create")
    public String getCreateUserAdminPage(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("title", "Create User");
        return "admin/user/create";
    }

    @PostMapping(path = "/user/create")
    public String createUserAdmin(@ModelAttribute("user") @Valid User user, BindingResult result,
            @RequestParam("avatarFile") MultipartFile avatarFile) {
        System.out.println(user);
        List<FieldError> errors = result.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(error.getDefaultMessage());
        }
        if (errors.size() > 0) {
            return "admin/user/create";
        }
        if (!avatarFile.isEmpty()) {
            String avatar = this.uploadService.uploadFile(avatarFile, "avatars");
            user.setAvatar(avatar);
        }
        User oldUser = this.userService.getUserByEmail(user.getEmail());
        if (oldUser == null) {
            String password = this.passwordEncoder.encode(user.getPassword());
            user.setPassword(password);
        }
        
        user.setRole(this.userService.getRoleByName(user.getRole().getName()));
        this.userService.createUser(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/user/{id}")
    public String viewUserDetail(@PathVariable Long id, Model model) {
        model.addAttribute("user", this.userService.getUserById(id));
        return "admin/user/detail";
    }

    @GetMapping("/user/{id}/edit")
    public String editUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", this.userService.getUserById(id));
        return "admin/user/create";
    }

    @GetMapping("/user/{id}/delete")
    public RedirectView deleteUser(@PathVariable Long id) {
        this.userService.deleteUser(this.userService.getUserById(id));
        final RedirectView redirectView = new RedirectView("/admin/users", true);
        return redirectView;
    }

}

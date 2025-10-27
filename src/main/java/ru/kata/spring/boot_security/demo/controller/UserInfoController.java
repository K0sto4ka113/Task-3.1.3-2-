package ru.kata.spring.boot_security.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.UserService;

@Controller
public class UserInfoController {

    private final UserService userService;

    public UserInfoController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/info")
    public String userInfo(Authentication authentication, Model model) {
        try {
            String email = authentication.getName();
            User user = userService.findUserByEmail(email);

            model.addAttribute("user", user);

            System.out.println("=== USER INFO CONTROLLER: User data loaded ===");
            return "user-info";
        } catch (Exception e) {
            e.printStackTrace();
            return "user-info";
        }
    }
}
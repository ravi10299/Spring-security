package com.authApplication.Spirng.Security.Controller;

import com.authApplication.Spirng.Security.Entity.Users;
import com.authApplication.Spirng.Security.Repository.UserRepository;
import com.authApplication.Spirng.Security.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new Users());
        return "register"; // This will render the register.html Thymeleaf template
    }

    @PostMapping("/register")
    public String createUser(@ModelAttribute("user") Users users) {
        userService.RegisterUser(users);
        return "redirect:/login"; // Redirect to login page after successful registration
    }

    @GetMapping("/user")
    public String userHome(Model model, Principal principal) {
        String username = principal.getName();
        Optional<Users> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isPresent()) {
            model.addAttribute("user", optionalUser.get()); // ✅ Pass actual Users object
        } else {
            // handle user not found
            return "redirect:/login";
        }

        return "user_home"; // Thymeleaf template
    }

    @GetMapping("/admin")
    public String adminPage(Model model ,Principal principal){
        String username = principal.getName();
        Optional<Users> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isPresent()) {
            model.addAttribute("user", optionalUser.get()); // ✅ Pass actual Users object
        } else {
            // handle user not found
            return "redirect:/login";
        }


        return "admin_home"; // loads admin_home.html // Thymeleaf template
    }



}

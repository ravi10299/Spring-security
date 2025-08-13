package com.authApplication.Spirng.Security.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerFile {

    @GetMapping("/home")
    public String home(){
        return "home"; // loads home.html from templates/
    }

//    @GetMapping("/admin")
//    public String adminPage(){
//        return "admin_home"; // loads admin_home.html
//    }

//    @GetMapping("/user")
//    public String userHome(){
//        return "user_home"; // loads user_home.html
//    }

    @GetMapping("/login")
    public String login(){
        return "custom_login"; // make sure login.html exists
    }

}

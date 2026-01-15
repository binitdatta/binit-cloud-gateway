package com.manh.gateway.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String chooseRealm() {
        // Render a simple HTML page with links to both realms
        return "login"; // This is login.html (Thymeleaf or plain HTML)
    }
}

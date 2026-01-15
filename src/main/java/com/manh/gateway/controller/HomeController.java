package com.manh.gateway.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

//    @GetMapping("/")
//    public String home(@AuthenticationPrincipal OidcUser user, Model model) {
//        if (user != null) {
//            model.addAttribute("username", user.getPreferredUsername());
//        }
//        return "index";
//    }


    @GetMapping("/")
    public String home(@AuthenticationPrincipal OidcUser user, Model model, HttpServletRequest request) {
        if (user != null) {
            model.addAttribute("username", user.getPreferredUsername());
        }

        String scheme = request.getScheme();              // http or https
        String serverName = request.getServerName();      // tenant01-auth.cp.manh.cloud
        int port = request.getServerPort();               // 30047

        model.addAttribute("apiBaseUrl", scheme + "://" + serverName + ":" + port);

        return "index";
    }

}


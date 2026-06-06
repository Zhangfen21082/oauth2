package com.example.oauth2.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal OAuth2User principal, Model model) {
        if (principal != null) {
            Map<String, Object> attributes = principal.getAttributes();
            model.addAttribute("login", attributes.get("login"));
            model.addAttribute("name", attributes.get("name"));
            model.addAttribute("avatarUrl", attributes.get("avatar_url"));
            model.addAttribute("htmlUrl", attributes.get("html_url"));
            model.addAttribute("company", attributes.get("company"));
            model.addAttribute("blog", attributes.get("blog"));
            model.addAttribute("location", attributes.get("location"));
            model.addAttribute("email", attributes.get("email"));
            model.addAttribute("followers", attributes.get("followers"));
            model.addAttribute("following", attributes.get("following"));
            model.addAttribute("publicRepos", attributes.get("public_repos"));
        }
        return "dashboard";
    }
}

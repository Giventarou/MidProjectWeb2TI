package com.example.springmvclab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Arrays;
import java.util.List;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("appName", "Spring MVC Lab");
        model.addAttribute("version", "1.0");
        model.addAttribute("author", "Given Asser Sianturi");

        List<String> tech = Arrays.asList("Spring Boot", "Thymeleaf", "Bootstrap", "Java 25");
        model.addAttribute("technologies", tech);

        return "about"; // Ini merujuk ke about.html
    }
}
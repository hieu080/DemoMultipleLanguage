package com.demomultiplelanguage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Locale;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Locale locale, Model model) {
        // In ra locale hiện tại để debug
        System.out.println(">>> Current Locale: " + locale);

        return "index"; // Trả về file index.html trong templates
    }
}

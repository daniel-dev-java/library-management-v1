package com.DanieLTheDev54.library.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/")  // Mapping the root URL of the application
public class HomeController {

    @GetMapping  // Handles GET requests for the root URL
    public String showHomePage() {
        return "index";  // Returns the 'index' view
    }
}

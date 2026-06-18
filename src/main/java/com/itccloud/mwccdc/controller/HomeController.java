package com.itccloud.mwccdc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class HomeController {

    @GetMapping("/")
    public String hello(Model model) {
        // Get server's local time and format it
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = now.format(formatter);

        // Pass variables to the HTML template
        model.addAttribute("name", "Bennett Riegel");
        model.addAttribute("major", "Cybersecurity");
        model.addAttribute("serverTime", formattedTime);

        // This matches your index-form.html template
        return "index-form"; 
    }
}
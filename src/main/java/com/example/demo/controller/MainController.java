package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @GetMapping("/qr")
    public String qrPage(Model model) {
        model.addAttribute("qrcode", "https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=Production");
        model.addAttribute("cloudUrl", "https://prod.example.com");
        return "qr";
    }
}

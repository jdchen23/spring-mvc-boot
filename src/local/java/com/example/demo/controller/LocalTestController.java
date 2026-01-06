package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LocalTestController {
    @GetMapping("/test-qr")
    public String testQrPage(Model model) {
        model.addAttribute("qrcode", "https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=TESTING");
        model.addAttribute("cloudUrl", "http://localhost:8080/test-mock");
        return "qr";
    }
}

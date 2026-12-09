package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@Controller 
public class PageController {
    @GetMapping("/")
    public String home() {
        return "general/homepage";
    }
    
    @GetMapping("/admin/pengguna")
    public String adminDash() {
        return "admin/ManajemenPengguna";
    }

     @GetMapping("/admin/tag")
    public String adminTag() {
        return "admin/ManajemenTag";
    }
}

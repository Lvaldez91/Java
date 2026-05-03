package com.lvd.apis.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// Components
@Controller
public class UserController {
    @GetMapping("/details")
    public String details(Model model) {
        return "User details";
    }
}

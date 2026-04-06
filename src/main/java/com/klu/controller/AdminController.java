package com.klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
  @GetMapping("/admin")
    public String adminAccess() {
        return "Welcome ADMIN - JWT Validated Successfully";
    }

    @GetMapping("/profile")
    public String userProfile() {
        return "User Profile - Authenticated via JWT";
    }
}
git package com.userdashboard.personalinfo.controller;

import com.userdashboard.personalinfo.entity.UserPersonalInfo;
import com.userdashboard.personalinfo.service.UserPersonalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*") // allow frontend call
public class UserPersonalInfoController {

    @Autowired
    private UserPersonalInfoService service;

    @PostMapping("/save")
    public String saveUserInfo(@RequestBody UserPersonalInfo user) {
        service.saveUserInfo(user);
        return "Personal information saved successfully";
    }
}


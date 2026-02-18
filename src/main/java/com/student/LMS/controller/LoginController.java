package com.student.LMS.controller;

import org.springframework.web.bind.annotation.*;

import com.student.LMS.dto.LoginDto;
import com.student.LMS.service.LoginService;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    private final LoginService service;

    public LoginController(LoginService service) {
        this.service = service;
    }

    @PostMapping
    public boolean login(@RequestBody LoginDto request) {

//        System.out.println("CONTROLLER USER = " + request.getUserName());
//        System.out.println("CONTROLLER PASS = " + request.getPassword());
       
        return service.verify(request.getUserName(), request.getPassword());
    }


}

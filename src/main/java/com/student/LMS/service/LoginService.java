package com.student.LMS.service;

import org.springframework.stereotype.Service;

import com.student.LMS.Model.User;
import com.student.LMS.repository.UserRepository;

@Service
public class LoginService {

    private final UserRepository repo;

    public LoginService(UserRepository repo) {
        this.repo = repo;
    }

    public boolean verify(String userName, String password) {

        User user = repo.findByUserName(userName);

        if (user == null) return false;

        return user.getPassword().equals(password);
    }
}

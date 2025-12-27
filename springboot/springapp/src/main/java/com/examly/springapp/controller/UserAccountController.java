package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.service.UserAccountService;

@RestController
@RequestMapping("/api")
public class UserAccountController {
    @Autowired
    UserAccountService userAccountService;

    @PostMapping("/users")
    public ResponseEntity<UserAccount> createUser(@RequestBody UserAccount userAccount){
        UserAccount savedUser=userAccountService.addUserAccount(userAccount);
        return new ResponseEntity<>(savedUser,HttpStatus.OK);
    }
}

package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService{
       @Autowired
    UserAccountRepo userAccountRepo;

    @Override
    public UserAccount addUserAccount(UserAccount userAccount){
        return userAccountRepo.save(userAccount);
    }

}

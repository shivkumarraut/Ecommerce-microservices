package com.ecommerce.userservice.service;

import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Userservice {

    @Autowired
    private UserRepository userrepo;

    public User register(User user){
        return userrepo.save(user);
    }

    public User resetpassword(User user){
        User existing=userrepo.findById(user.getId()).orElseThrow(()->new RuntimeException("User Not Found"));
        existing.setPassword(user.getPassword());
        existing.setConfirmpassword(user.getConfirmpassword());
        return userrepo.save(existing);
    }
}

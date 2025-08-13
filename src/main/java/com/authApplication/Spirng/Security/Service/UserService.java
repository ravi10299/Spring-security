package com.authApplication.Spirng.Security.Service;

import com.authApplication.Spirng.Security.Entity.Users;
import com.authApplication.Spirng.Security.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;


    public Users RegisterUser(Users users) {
        Users users1 = new Users();
        users1.setUsername(users.getUsername());
        users1.setPassword(passwordEncoder.encode(users.getPassword()));
        users1.setRoles(users.getRoles());
        return userRepository.save(users1);
    }
}

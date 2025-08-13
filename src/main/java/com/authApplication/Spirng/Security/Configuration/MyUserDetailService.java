package com.authApplication.Spirng.Security.Configuration;

import com.authApplication.Spirng.Security.Entity.Users;
import com.authApplication.Spirng.Security.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Optional<Users> user =  userRepository.findByUsername(username);
      if (user.isPresent()){
          var userObj = user.get();
          return User.builder()
                  .username(userObj.getUsername())
                  .password(userObj.getPassword())
                  .roles(userObj.getRoles())
                  .build();

      }else {
          throw new UsernameNotFoundException(username);
      }

    }
}

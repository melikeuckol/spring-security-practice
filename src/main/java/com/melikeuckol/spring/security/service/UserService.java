package com.melikeuckol.spring.security.service;

import com.melikeuckol.spring.security.models.User;
import com.melikeuckol.spring.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

   @Autowired
    PasswordEncoder encoder;

   @Autowired
    AuthenticationManager authenticationManager;

   @Autowired
   JWTService jwtService;

    public User register(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String verify(User user){
        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
                if(authentication.isAuthenticated())
                    return jwtService.generateToken(user.getUsername());
                else
                    return "Fail";
    }
}

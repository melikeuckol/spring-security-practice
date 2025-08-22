package com.melikeuckol.spring.security.service;


import com.melikeuckol.spring.security.models.User;
import com.melikeuckol.spring.security.models.UserPrincipal;
import com.melikeuckol.spring.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;



@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Aranan kullanıcı: " + username + " - Tüm kullanıcılar: " +
                userRepository.findAll());
        System.out.println("aranan username:" +username);
         User user=userRepository.findByUsername(username);

         if (user ==null){
             System.out.println("User not found");
             throw new UsernameNotFoundException("user not found");
         }
        System.out.println("bulunan user:"+user.getUsername());
         return new UserPrincipal(user);



    }
}

package com.melikeuckol.spring.security.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity


public class SecurityConfiguration {
    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    JwtFilter jwtFilter;

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(12);
    }



    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
      return
              http.csrf(customizer->customizer.disable())
                      .httpBasic(Customizer.withDefaults())
                      .authenticationProvider(authenticationProvider())
                      //.formLogin(Customizer.withDefaults())
                      .sessionManagement(session->
                              session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                      .authorizeHttpRequests(request-> request.requestMatchers("register","login")
                              .permitAll()
                              .anyRequest().authenticated())
                      .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                      .build();
    }

//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user1=User
//                .withDefaultPasswordEncoder()
//                .username("murat")
//                .password("kalp")
//                .roles("USER")
//                .build();
//
//        UserDetails user2=User
//                .withDefaultPasswordEncoder()
//                .username("bilgen")
//                .password("anne")
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user1,user2);
//
//    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider= new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


}







package com.example.demo.config;


import com.example.demo.Service.UserServiceimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {


//    @Autowired
//    private UserServiceimpl userServiceimpl;

//    @Autowired
//    private PasswordEncoder passwordEncoder;


    // password
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();

    }

    //Security Configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/register").permitAll()
                                .requestMatchers("/users/**").hasRole("ADMIN") // only admin access user


                                // patient
                                .requestMatchers("/admin/**").hasRole("ADMIN") // admin only patient access
                                .requestMatchers("/admin/**").hasRole("PATIENT") //  patient only patient access
//                                .requestMatchers("/admin/**").hasAnyRole("ADMIN" , "PATIENT")  // admin and patient access patient


                                // doctor
                                .requestMatchers("/admin/doctor/**").hasRole("ADMIN") //  only admin access doctor
//                                .requestMatchers("/admin/doctor/**").hasRole("DOCTOR") //  only doctor access doctor


                                //department
                                .requestMatchers("/admin/department/**").hasRole("ADMIN") // only admin access deparment


                                //appointment
//                                .requestMatchers("/admin/appointment/**").hasRole("PATIENT") // only patient acces appointment
                                .requestMatchers("/admin/appointment/**").hasRole("ADMIN") // only admin acces appointment


                                //billing
                                .requestMatchers("/biling/**").hasRole("ADMIN") // only admin access bill genrate


                        .anyRequest().authenticated()
                )
                .httpBasic(httpBasic -> {});

        return http.build();
    }


    // Authentication Manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }



//    // Authentication Provider
//    @Bean
//    public AuthenticationProvider authenticationProvider() {
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        provider.setUserDetailsService(userServiceimpl);
//        provider.setPasswordEncoder(passwordEncoder());
//        return provider;
//    }





}

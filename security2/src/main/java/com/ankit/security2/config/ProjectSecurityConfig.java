package com.ankit.security2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

/*
 * Copyright (c) 2025 Ayshi Shannidhya Panda. All rights reserved.
 *
 * This source code is confidential and intended solely for internal use.
 * Unauthorized copying, modification, distribution, or disclosure of this
 * file, via any medium, is strictly prohibited.
 *
 * Project: Neptune Bank
 * Author: Ayshi Shannidhya Panda
 * Created on: 16-08-2025
 */
@Configuration
public class ProjectSecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests((requests) -> requests.anyRequest().permitAll());
//        http.authorizeHttpRequests((requests) -> requests.anyRequest().denyAll();
        http.authorizeHttpRequests((requests) -> requests
                .requestMatchers(
                        "/myAccount",
                        "/myBalance",
                        "/myBalance",
                        "/myCards",
                        "/myLoans")
                .authenticated()
                .requestMatchers("/notices","/contact","/error").permitAll());

        http.formLogin(withDefaults());
        http.httpBasic(withDefaults());

//        http.formLogin(httpSecurityFormLoginConfigurer ->
//                httpSecurityFormLoginConfigurer.disable());

//        http.formLogin(flc -> flc.disable());
//        http.httpBasic(hbc ->hbc.disable());

        return http.build();
    }

//    public static void main(String[] args) {
//        Thread th = new Thread(() -> {
//            System.out.println("Hello from a thread!");
//        });

    }

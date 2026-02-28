package org.pm.stack.authservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration//Spring makes this class as Configuration class
public class SecurityConfig {

    /*Configuring spring security.
          Basically Spring Security is pretty restrictive out of the application*/

    @Bean/*Bean will create Class and store object for this method in spring container*/
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        /*Allow all request instead of blocking all the request*/
        http.authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
                .csrf(AbstractHttpConfigurer::disable);//stop CROSS site request forgery
        return http.build();
    }

    @Bean/*Bean will create Class and store object for this method in spring container*/
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}

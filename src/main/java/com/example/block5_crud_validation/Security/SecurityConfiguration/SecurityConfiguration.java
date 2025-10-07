package com.example.block5_crud_validation.Security.SecurityConfiguration;

import com.example.block5_crud_validation.Security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
// Enable web security configuration in the app
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        return httpSecurity
                // Disable CSRF protection
                .csrf(AbstractHttpConfigurer::disable)
                // Allows frames from the same origin. If we don't include this line, we wouldn't be able to see the H2 database interface

                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // Permite frames desde el mismo origen
                // Defines the authorization rules for the routes of the app
                .authorizeHttpRequests(registry -> {
                    registry.requestMatchers("/authenticate/**").permitAll();
                    registry.requestMatchers("/admin","/persons/admin/**", "/students/admin", "/subjects/admin", "/teachers/admin").hasRole("ADMIN");
                    registry.requestMatchers("/h2-console/**").permitAll(); // <-- I have added this line to allow us to access to the database interface
                    registry.anyRequest().authenticated();
                })
                // Allows the access without authentication to the routes related with login
                // .formLogin(AbstractAuthenticationFilterConfigurer::permitAll)
                // Add the jwt filter before the authentication with username and password.
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        return userDetailsService;
    }

    // This bean authenticate users
    @Bean
    public AuthenticationProvider authenticationProvider(){
        // Is a supplier of authentication that uses UserDetailsService to load details of the user from a database.
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        // Set the passwordEncoder that we are going to use to codify and verify the passwords.
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(){
        return new ProviderManager(authenticationProvider());
    }
}

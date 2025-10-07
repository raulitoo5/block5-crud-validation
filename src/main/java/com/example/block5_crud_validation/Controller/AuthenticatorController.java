package com.example.block5_crud_validation.Controller;

import com.example.block5_crud_validation.Dto.Person.Input.AuthenticateDto;
import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Service.AuthService.AuthService;
import jakarta.servlet.ServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authenticate")
public class AuthenticatorController {

    @Autowired
    private AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthenticateDto authenticateDto) throws Exception {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(authService.login(authenticateDto));
    }

    @PostMapping("/register")
    public ResponseEntity<String> createUser(@RequestBody CreatePersonDto createPersonDto, ServletRequest servletRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(createPersonDto));
    }
}

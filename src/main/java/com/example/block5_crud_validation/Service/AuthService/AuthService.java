package com.example.block5_crud_validation.Service.AuthService;

import com.example.block5_crud_validation.Dto.Person.Input.AuthenticateDto;
import com.example.block5_crud_validation.Dto.Person.Input.CreatePersonDto;
import com.example.block5_crud_validation.Mapper.PersonMapper;
import com.example.block5_crud_validation.Repository.PersonRepository;
import com.example.block5_crud_validation.Security.MyUserDetailService;
import com.example.block5_crud_validation.Security.Webtoken.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private MyUserDetailService myUserDetailService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonMapper personMapper;

    public String login(AuthenticateDto authenticateDto) throws Exception {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    authenticateDto.username(), authenticateDto.password()
            ));
            if (authentication.isAuthenticated()) {
                return jwtService.generateToken(myUserDetailService.loadUserByUsername(authenticateDto.username()));
            } else {
                throw new UsernameNotFoundException("Invalid username or password");
            }
        }catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    public String register(@RequestBody CreatePersonDto createPersonDto){
        createPersonDto.setPassword(passwordEncoder.encode(createPersonDto.getPassword()));
        personRepository.save(personMapper.toEntity(createPersonDto));

        UserDetails userDetails = myUserDetailService.loadUserByUsername(createPersonDto.getUsername());

        String token =  jwtService.generateToken(userDetails);

        return token;
    }
}

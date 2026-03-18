package com.jetacademy.springsecurity.service;

import com.jetacademy.springsecurity.dao.entity.UserEntity;
import com.jetacademy.springsecurity.dao.repository.UserRepository;
import com.jetacademy.springsecurity.dto.UserLoginDto;
import com.jetacademy.springsecurity.dto.UserRegisterDto;
import com.jetacademy.springsecurity.helper.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public String registration(UserRegisterDto dto){
        var user = UserEntity.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .password(passwordEncoder.encode(dto.getPassword()))
                .balance(dto.getBalance())
                .email(dto.getEmail())
                .build();
        userRepository.save(user);
        return "Successful";
    }

    public String login(UserLoginDto dto) throws Exception{
        var user = userRepository.getByName(dto.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new RuntimeException("Name or password incorrect");
        }
        else {

            return jwtService.generateToken(user.getName());
        }
    }
}

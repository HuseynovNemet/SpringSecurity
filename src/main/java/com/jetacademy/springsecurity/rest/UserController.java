package com.jetacademy.springsecurity.rest;

import com.jetacademy.springsecurity.dto.UserLoginDto;
import com.jetacademy.springsecurity.dto.UserRegisterDto;
import com.jetacademy.springsecurity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/register")
    public String SingIn(@RequestBody UserRegisterDto dto){
       return userService.registration(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<String> SingUp(@RequestBody UserLoginDto dto) throws Exception {
        return ResponseEntity.ok(userService.login(dto));
    }
}

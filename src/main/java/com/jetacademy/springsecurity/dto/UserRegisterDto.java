package com.jetacademy.springsecurity.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRegisterDto {

    String name;
    String surname;
    String password;
    Double balance;
    String email;
}

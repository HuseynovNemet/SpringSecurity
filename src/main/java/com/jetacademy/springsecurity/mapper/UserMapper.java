package com.jetacademy.springsecurity.mapper;

import com.jetacademy.springsecurity.dao.entity.UserEntity;
import com.jetacademy.springsecurity.dto.UserRegisterDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toEntity(UserRegisterDto dto);
    UserRegisterDto toDto(UserEntity entity);

}

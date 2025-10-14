package com.example.rpo.mapper;


import com.example.rpo.dto.UserDTO;
import com.example.rpo.model.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDto(User user);
    User toEntity(UserDTO userDTO);

    List<UserDTO> toDtoList(List<User> users);
}
package com.example.rpo.service;
import com.example.rpo.dto.UserDTO;
import com.example.rpo.mapper.UserMapper;
import com.example.rpo.model.User;
import com.example.rpo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private  final UserMapper userMapper;

    public UserDTO create(UserDTO userDTO){
        User user = userMapper.toEntity(userDTO);
        User saved = userRepository.save(user);

        return userMapper.toDto(saved);
    }

    public List<UserDTO> getAll(){
        return userMapper.toDtoList(userRepository.findAll());
    }

    public UserDTO getById(Long id){
        return userMapper.toDto(userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No user with this id" + id)));
    }

    public UserDTO update(Long id, UserDTO userDTO){
        User existing = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No developer with this id" + id));

        existing.setName(userDTO.getName());
        existing.setCountry(userDTO.getCountry());
        User updated = userRepository.save(existing);

        return userMapper.toDto(updated);
    }

    public void delete(Long id){
        userRepository.deleteById(id);
    }
}

package com.example.rpo.controller;
import com.example.rpo.dto.UserDTO;
import com.example.rpo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

        @PostMapping
        public UserDTO createUser(@RequestBody UserDTO userDTO){
            return userService.create(userDTO);
        }
        @GetMapping
        public List<UserDTO> getAllUsers(){
            return userService.getAll();
        }
        @GetMapping("/{id}")
        public UserDTO getById (@PathVariable Long id   ){
            return userService.getById(id);
        }

        @PutMapping( "/{id}")
        public UserDTO updateById(@PathVariable Long id, @RequestBody UserDTO userDTO ){
            return userService.update(id, userDTO);
        }

        @DeleteMapping("/{id}" )
        public void deleteById( @PathVariable Long id) {
            userService.delete(id);
        }

}

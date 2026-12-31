package dev.nikhil.rbac.controller;

import dev.nikhil.rbac.dto.SignupAuthDto;
import dev.nikhil.rbac.dto.UserDto;
import dev.nikhil.rbac.mapper.AuthUserMapper;
import dev.nikhil.rbac.model.Note;
import dev.nikhil.rbac.model.User;
import dev.nikhil.rbac.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthUserMapper mapper;

    @GetMapping("/signup")
    public ResponseEntity<UserDto> register(@Validated @RequestBody SignupAuthDto user){
        return new ResponseEntity(userService.register(user), HttpStatus.CREATED);
    }


}

package dev.nikhil.rbac.mapper;

import dev.nikhil.rbac.dto.SignupAuthDto;
import dev.nikhil.rbac.dto.UserDto;
import dev.nikhil.rbac.enums.RoleEnum;
import dev.nikhil.rbac.model.Role;
import dev.nikhil.rbac.model.User;
import dev.nikhil.rbac.repository.RoleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class AuthUserMapper {

    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;

    public User from(SignupAuthDto dto, Set<Role> roles, String encodedPassword) {
        User user = new User();
        user.setUserName(dto.getUsername());
        user.setHashedPassword(encodedPassword);
        user.setRoles(new ArrayList<>(roles));
        return user;
    }

    public UserDto to(User user) {
        UserDto dto = new UserDto();
        dto.setUsername(user.getUserName());
        dto.setId(user.getId());
        return dto;
    }
}

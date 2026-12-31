package dev.nikhil.rbac.service;

import dev.nikhil.rbac.dto.SignupAuthDto;
import dev.nikhil.rbac.dto.UserDto;
import dev.nikhil.rbac.enums.RoleEnum;
import dev.nikhil.rbac.exception.UserAlreadyExistException;
import dev.nikhil.rbac.mapper.AuthUserMapper;
import dev.nikhil.rbac.model.Role;
import dev.nikhil.rbac.model.User;
import dev.nikhil.rbac.repository.RoleRepo;
import dev.nikhil.rbac.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthUserMapper authUserMapper;

    @Transactional
    public UserDto register(SignupAuthDto dto) {
        if (userRepository.findByUserName(dto.getUsername()).isPresent()) {
            throw new UserAlreadyExistException("User already exists: " + dto.getUsername());
        }

        Set<String> roleNames = resolveRoleNames(dto.getRoles());
        Set<Role> roles = roleNames.isEmpty()
                ? Set.of()
                : new LinkedHashSet<>(roleRepo.findByNameIn(roleNames));

        if (roles.size() != roleNames.size()) {
            throw new IllegalArgumentException("One or more roles do not exist");
        }

        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        User saved = userRepository.save(authUserMapper.from(dto, roles, encodedPassword));
        return authUserMapper.to(saved);
    }

    private Set<String> resolveRoleNames(List<Integer> codes) {
        if (codes == null || codes.isEmpty()) {
            return Set.of();
        }
        Set<String> names = new LinkedHashSet<>();
        for (Integer code : codes) {
            RoleEnum roleEnum = switch (code) {
                case 0 -> RoleEnum.USER;
                case 1 -> RoleEnum.STAFF;
                case 2 -> RoleEnum.ADMIN;
                default -> throw new IllegalArgumentException("Invalid role code: " + code);
            };
            names.add(roleEnum.name());
        }
        return names;
    }
}
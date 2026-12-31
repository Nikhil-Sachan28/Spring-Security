package dev.nikhil.rbac.service;

import dev.nikhil.rbac.model.Privilege;
import dev.nikhil.rbac.model.Role;
import dev.nikhil.rbac.model.User;
import dev.nikhil.rbac.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Set<GrantedAuthority> authorities = new LinkedHashSet<>();

        if (user.getRoles() != null) {
            for (Role role : user.getRoles()) {
                if (role == null) continue;

                if (role.getName() != null && !role.getName().isBlank()) {
                    String roleName = role.getName().startsWith("ROLE_")
                            ? role.getName()
                            : "ROLE_" + role.getName();
                    authorities.add(new SimpleGrantedAuthority(roleName));
                }

                if (role.getPrivileges() != null) {
                    for (Privilege privilege : role.getPrivileges()) {
                        if (privilege != null && privilege.getName() != null && !privilege.getName().isBlank()) {
                            authorities.add(new SimpleGrantedAuthority(privilege.getName()));
                        }
                    }
                }
            }
        }

        boolean disabled = user.getState() != null && !"ACTIVE".equalsIgnoreCase(user.getState().name());

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUserName())
                .password(user.getHashedPassword())
                .authorities(authorities)
                .disabled(disabled)
                .build();


    }
}
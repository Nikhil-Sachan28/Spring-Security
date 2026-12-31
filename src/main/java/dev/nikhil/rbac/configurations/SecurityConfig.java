package dev.nikhil.rbac.configurations;

import dev.nikhil.rbac.enums.PrivilegeEnum;
import dev.nikhil.rbac.enums.RoleEnum;
import dev.nikhil.rbac.filter.LoggingFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
//@EnableMethodSecurity // optional, if you later use @PreAuthorize
@RequiredArgsConstructor
public class SecurityConfig {

    private final LoggingFilter loggingFilter;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public RoleHierarchy roleHierarchy() {
        return RoleHierarchyImpl.fromHierarchy("""
            ROLE_ADMIN > ROLE_STAFF
            ROLE_STAFF > ROLE_USER
            """);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/signup", "/login").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/**").hasAuthority("ROLE_" + RoleEnum.ADMIN)
                        .requestMatchers(HttpMethod.POST, "/**").hasAuthority("ROLE_" + RoleEnum.STAFF)
                        .requestMatchers(HttpMethod.PUT, "/**").hasAuthority("ROLE_" + RoleEnum.STAFF)
                        .requestMatchers(HttpMethod.PATCH, "/**").hasAuthority("ROLE_" + RoleEnum.STAFF)
                        .requestMatchers(HttpMethod.GET, "/**").hasAuthority("ROLE_" + RoleEnum.USER)
                        .anyRequest().denyAll()
                )
                .addFilterBefore(loggingFilter, UsernamePasswordAuthenticationFilter.class)
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}
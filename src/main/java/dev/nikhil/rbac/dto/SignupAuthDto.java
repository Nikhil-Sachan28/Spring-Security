package dev.nikhil.rbac.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SignupAuthDto {
    @Email
    @NonNull
    private String username;
    @Size(min = 5)
    private String password;

    @NonNull
    private List<Integer> roles;
}

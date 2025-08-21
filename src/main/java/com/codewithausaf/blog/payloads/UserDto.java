package com.codewithausaf.blog.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {
    private int id;
    @NotNull
    @NotEmpty(message = "Name should not be empty")
    @Size(min = 2, message = "Name should have at least 2 characters")
    private String name;

    @Email(message = "Email address is not valid")
    private String email;
    @NotNull(message = "Password should not be empty")
    @Size(min = 8, message = "Password should have at least 8 characters")
    private String password;
    private String about;
}

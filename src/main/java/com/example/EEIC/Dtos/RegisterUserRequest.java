package com.example.EEIC.Dtos;

import com.example.EEIC.Validations.LowerCase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RegisterUserRequest {

    @NotBlank(message = "this field can't be empty")
    @Size(max = 255, message = "name must be less than equal to 255 characters")
    private String name;
    @NotBlank(message = "this field can't be empty")
    @Email(message = "please provide a valid email")
    @LowerCase(message = "all letters in the email should be lowercase")
    private String email;
    @NotBlank(message="this field can't be empty")
    @Size(min=6,max=16,message = "password should be between 6 to 16 characters")
    private String password;

}

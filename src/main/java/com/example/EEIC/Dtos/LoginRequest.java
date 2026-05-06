package com.example.EEIC.Dtos;

import com.example.EEIC.Validations.LowerCase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class LoginRequest {

    @Email(message = "please enter a valid email")
    @NotBlank(message = "this field can't left blank")
    @LowerCase(message = "All letters should be in lowercase")
    private String email;
    @NotBlank(message = "this field can not be blank")
    @Size(min=6,max=16,message = "password should be between 6 to 16 character long")
    private String password;
}

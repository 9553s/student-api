package com.extio.studentApi.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequest {


    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "course is required")
    private String course;

    @NotBlank(message = "Email is required")
    @Email(message = "enter a valid email")
    private String email;



}

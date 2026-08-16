package com.example.jobtrackerservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruiterRequest {

    @NotBlank(message = "Recruiter name is required")
    private String name;

    @NotBlank(message = "Recruiter email is required")
    @Email(message = "Email should be valid")
    private String email;

    private String phoneNumber;

    private String linkedinProfile;
}


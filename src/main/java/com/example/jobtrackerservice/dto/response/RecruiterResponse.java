package com.example.jobtrackerservice.dto.response;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruiterResponse {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String linkedinProfile;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


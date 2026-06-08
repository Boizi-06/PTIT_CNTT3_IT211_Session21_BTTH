package com.example.btth.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtRes {

    private String fullName;

    private String accessToken;

    private String refreshToken;

    private String role;
}
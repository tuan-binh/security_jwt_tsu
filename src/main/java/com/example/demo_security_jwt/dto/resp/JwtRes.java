package com.example.demo_security_jwt.dto.resp;

import com.example.demo_security_jwt.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class JwtRes {
    private String token;
    @Builder.Default
    private String type = "Bearer";
    private User user;
}

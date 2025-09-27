package com.example.demo_security_jwt.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@Slf4j
public class JwtService {

    private Long jwtExpiration = 900000L;

    private String jwtSecret = "tsubasa_jv250211";

    // tạo jwt
    public String generateToken(String username) {
        return Jwts.builder()
                // set payload trong jwt
                .setSubject(username)
                // set thời gian bắt đầu
                .setIssuedAt(new Date(System.currentTimeMillis()))
                // set thời gian kết thúc
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                // set chữ ký trong jwt
                .signWith(SignatureAlgorithm.HS256,jwtSecret)
                .compact();
    }

    // giải mã jwt
    public String getSubjectFromToken(String token) {
        // giải mã và lấy subject trong body ra
        return Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // validate jwt
    public boolean validateToken(String token) {
        try {
            // parser nếu lỗi thì sẽ nhảy vào catch
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // hiển thị lỗi log trong ứng dụng
            log.error("Un Authentication {}",e.getMessage());
            return false;
        }
    }

}

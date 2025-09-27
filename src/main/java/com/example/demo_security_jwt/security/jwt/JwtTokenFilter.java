package com.example.demo_security_jwt.security.jwt;

import com.example.demo_security_jwt.security.principal.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private MyUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = getTokenFromRequest(request);
            if(token!=null && jwtService.validateToken(token)){
                // giải mã và lấy username từ subject trong token
                String username = jwtService.getSubjectFromToken(token);

                // tìm ra đối tượng UserDetails
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // Xác thực thông qua userDetails tạo ra đối tượng Authentication
                Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // Lưu nó vào SecurityContextHolder
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        catch (Exception e) {

        }
        // sau khi xác thực xong bằng token thì đi đến filter khác nếu ko có filter khác sẽ đến controller
        filterChain.doFilter(request,response);
    }

    public String getTokenFromRequest(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        // Bearer asjdajklsdhjkashjdksaldkasdklasdaslda
        // 01234567
        if(header != null && header.startsWith("Bearer ")){
            return header.substring(7);
        }
        return null;
    }

}

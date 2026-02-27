package com.banmo.platform.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // POST 요청 시 액세스 거부 방지를 위해 잠시 비활성화
                .headers(headers -> headers.frameOptions(frame -> frame.disable())) // H2 콘솔 등을 쓸 경우 대비
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/signup", "/posts/**").permitAll()
                        .requestMatchers("/chat/**").authenticated()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler((request, response, authentication) -> {
                            System.out.println("=== [STEP 2] 로그인 성공 핸들러 진입 ===");

                            String redirectURL = request.getParameter("redirectURL");
                            System.out.println("폼에서 전달된 redirectURL: " + redirectURL);

                            if (redirectURL != null && !redirectURL.isEmpty() && !redirectURL.equals("null")) {
                                System.out.println("결정된 목적지: " + redirectURL);
                                response.sendRedirect(redirectURL);
                            } else {
                                System.out.println("결정된 목적지: 메인 페이지(/)");
                                response.sendRedirect("/");
                            }
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                );

        return http.build();
    }
}

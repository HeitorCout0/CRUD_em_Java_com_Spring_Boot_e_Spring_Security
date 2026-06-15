// config/SecurityConfig.java
package com.estudosJava.Heitor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity   // ← habilita o @PreAuthorize nos controllers
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  // desabilita CSRF para APIs REST
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()  // libera o console H2
                        .anyRequest().authenticated()                   // o resto exige login
                )
                .httpBasic(basic -> {});  // autenticação via usuário/senha no header

        // necessário para o H2 console funcionar no browser
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // usuários em memória (para estudo — em produção viria do banco)
        var user = User.withDefaultPasswordEncoder()
                .username("jogador")
                .password("123")
                .roles("JOGADOR")
                .build();

        var mestre = User.withDefaultPasswordEncoder()
                .username("mestre")
                .password("123")
                .roles("MESTRE")
                .build();

        return new InMemoryUserDetailsManager(user, mestre);
    }
}
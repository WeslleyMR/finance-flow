package com.github.WeslleyMR.backend.config;
import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //Indica que a classe contém configurações do String
public class SecurityConfig {
    @Bean //Registra configuração de segurança do String, o Bean é usado para fazer uma configuração fixa
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.
                dispatcherTypeMatchers(DispatcherType.ERROR).permitAll().
                requestMatchers("/api/health", "/api/transactions").permitAll().anyRequest().
                authenticated()).formLogin(form -> form.disable()).httpBasic(basic -> basic.disable());
        return http.build();
    }
}

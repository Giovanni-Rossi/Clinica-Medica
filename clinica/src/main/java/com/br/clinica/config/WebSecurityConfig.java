package com.br.clinica.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.br.clinica.config.CustomAuthenticationSuccessHandler;
import com.br.clinica.security.UsuarioDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
    @Autowired
    private CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;


    @Bean
    public UserDetailsService clienteDetailsService() {
        return new UsuarioDetailsServiceImpl();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider clienteAuthenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(clienteDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((authz) -> authz
                    .requestMatchers("/error", "/login/**", "/js/**").permitAll()
                    .requestMatchers("/css/**", "/image/**", "/webjars/**").permitAll()
                    // Security: Permit account creation but restrict access to listings and other modifications
                    .requestMatchers(org.springframework.http.HttpMethod.POST, "/clientes").permitAll()
                    .requestMatchers(org.springframework.http.HttpMethod.POST, "/medicos").hasRole("ADMIN")

                    // Restrict access to patient/doctor data
                    .requestMatchers("/clientes/**", "/api/clientes/**").hasAnyRole("ADMIN", "CLIENTE")
                    .requestMatchers("/medicos/**", "/api/medicos/**").authenticated()
                    .requestMatchers("/consultas/**", "/api/consultas/**").authenticated()

                    .anyRequest().authenticated())
            // Security: CSRF is disabled to simplify frontend integration (React/AJAX)
            // In a production environment, it should be enabled with a proper CSRF token strategy.
            .csrf(AbstractHttpConfigurer::disable)
            .formLogin((form) -> form
                    .loginPage("/login")
                    .successHandler(customAuthenticationSuccessHandler)
                    .permitAll())
            .logout((logout) -> logout
                    .logoutSuccessUrl("/").permitAll());

        return http.build();
    }

    }

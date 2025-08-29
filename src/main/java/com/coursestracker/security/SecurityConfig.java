package com.coursestracker.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, HandlerMappingIntrospector introspector)
            throws Exception {

        MvcRequestMatcher.Builder mvc = new MvcRequestMatcher.Builder(introspector);

        return http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(mvc.pattern("/secure/**")).hasRole("ADMIN") // Only ADMIN can access secure pages
                        .requestMatchers(mvc.pattern("/css/**")).permitAll()        // Allow access to CSS
                        .requestMatchers(mvc.pattern("/permission-denied")).permitAll() // Allow error page
                        .requestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).hasAnyRole("USER", "ADMIN") // H2 access for USER and ADMIN
                        .requestMatchers(mvc.pattern("/**")).hasAnyRole("USER", "ADMIN") // All other routes accessible to USER and ADMIN
                )
                .csrf(csrf -> csrf.ignoringRequestMatchers(
                        AntPathRequestMatcher.antMatcher("/h2-console/**")
                ).disable()) // Disable CSRF for H2 console
                .headers(headers -> headers.frameOptions(
                        HeadersConfigurer.FrameOptionsConfig::disable)) // Disable X-Frame-Options for H2
                .formLogin(Customizer.withDefaults()) // Default form login
                .exceptionHandling(exception ->
                        exception.accessDeniedPage("/permission-denied")) // Custom access denied page
                .logout(logout -> logout.permitAll()) // Allow everyone to log out
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}

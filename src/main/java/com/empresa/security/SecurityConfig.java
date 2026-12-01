package com.empresa.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsService userDetailsService;
    private final JwtEntryPoint jwtEntryPoint;
    private final JwtProvider jwtProvider;

    @Bean
    JwtTokenFilter jwtTokenFilter() {
        return new JwtTokenFilter(jwtProvider, userDetailsService);
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider =
                new DaoAuthenticationProvider(userDetailsService);

        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    @Bean
    AuthenticationManager authenticationManager(
            AuthenticationConfiguration authConfiguration) throws Exception {

        return authConfiguration.getAuthenticationManager();
    }

    // Configuracion CORS para Local y Render
    @Bean
    UrlBasedCorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of(
                "http://localhost:4200",
                "https://frontend-sistema-academico.onrender.com"
        ));

        configuration.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"
        ));

        configuration.setAllowedHeaders(List.of("*"));

        configuration.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            .exceptionHandling(exp -> exp.authenticationEntryPoint(jwtEntryPoint))
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/dataCatalogo/**").permitAll()
                .requestMatchers("/api/usuario/**").permitAll()
                .requestMatchers(HttpMethod.OPTIONS, "/api/cursos/consulta", "/api/cursos/reporte")
                .permitAll()
                .requestMatchers("/api/cursos/consulta", "/api/cursos/reporte")
                .access((authentication, context) -> new AuthorizationDecision(
                        authentication.get().getPrincipal() instanceof UsuarioPrincipal usuario
                        && usuario.getOpciones().stream()
                            .anyMatch(opcion -> "crudCurso".equals(opcion.getRuta()))))
                .requestMatchers("/api/cursos/**").permitAll()
                .requestMatchers(HttpMethod.OPTIONS, "/api/estudiantes/consulta", "/api/estudiantes/reporte")
                .permitAll()
                .requestMatchers("/api/estudiantes/consulta", "/api/estudiantes/reporte")
                .access((authentication, context) -> new AuthorizationDecision(
                        authentication.get().getPrincipal() instanceof UsuarioPrincipal usuario
                        && usuario.getOpciones().stream()
                            .anyMatch(opcion -> "crudUsuario".equals(opcion.getRuta()))))
                .requestMatchers("/api/estudiantes/**").permitAll()

                .requestMatchers(HttpMethod.OPTIONS,
                        "/api/matriculas/consulta",
                        "/api/matriculas/reporte")
                .permitAll()

                .requestMatchers(
                        "/api/matriculas/consulta",
                        "/api/matriculas/reporte")
                .access((authentication, context) -> new AuthorizationDecision(
                        authentication.get().getPrincipal() instanceof UsuarioPrincipal usuario
                        && usuario.getOpciones().stream()
                            .anyMatch(opcion ->
                                "registroMatricula".equals(opcion.getRuta()))))

                .requestMatchers("/api/matriculas/**").permitAll()
                .requestMatchers("/api/profesores/**").permitAll()
                .requestMatchers("/api/secciones/**").permitAll()
                .requestMatchers("/api/util/**").permitAll()

                .anyRequest().authenticated());

        http.authenticationProvider(authenticationProvider());

        http.addFilterBefore(
                jwtTokenFilter(),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
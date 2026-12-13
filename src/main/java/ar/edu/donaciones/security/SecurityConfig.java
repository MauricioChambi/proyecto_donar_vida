package ar.edu.donaciones.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desactivamos CSRF porque trabajamos con una API REST
                .csrf(csrf -> csrf.disable())

                // Definimos que rutas son publicas y que roles entran a cada una
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/registro/**").permitAll()
                        .requestMatchers("/hospital/**", "/alerta/crear-alerta").hasRole("HOSPITAL")
                        .requestMatchers("/donante/**", "/perfil/donante/**", "/perfil/editar-perfil/**").hasRole("DONANTE")
                        .anyRequest().authenticated()
                )

                // Habilita autenticacion basica para probar en Postman
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // Encriptador obligatorio para contraseñas (nunca se guardan en texto plano)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

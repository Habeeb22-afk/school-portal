package org.example.schoolportal;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(AppUserRepository users) {
        return username -> users.findByUsername(username)
                .map(u -> User.withUsername(u.getUsername())
                        .password(u.getPassword())
                        .roles(u.getRole())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("No such user"));
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/hello").permitAll()
                        .requestMatchers(HttpMethod.GET, "/students").authenticated()
                        .requestMatchers("/students/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/students").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/scores").hasAnyRole("ADMIN", "TEACHER")
                        .requestMatchers(HttpMethod.GET, "/scores").hasAnyRole("ADMIN", "TEACHER")
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(
                "http://localhost:5173",
                System.getenv().getOrDefault("FRONTEND_URL", "http://localhost:5173")));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    // Creates demo accounts so you can log in. Development only.
    @Bean
    CommandLineRunner createAdmin(AppUserRepository users, PasswordEncoder encoder) {
        String adminPw = System.getenv().getOrDefault("ADMIN_PASSWORD", "admin123");
        String teacherPw = System.getenv().getOrDefault("TEACHER_PASSWORD", "teacher123");
        String studentPw = System.getenv().getOrDefault("STUDENT_PASSWORD", "student123");
        return args -> {
            if (users.findByUsername("admin").isEmpty()) {
                users.save(new AppUser("admin", encoder.encode(adminPw), "ADMIN"));
            }
            if (users.findByUsername("teacher1").isEmpty()) {
                users.save(new AppUser("teacher1", encoder.encode(teacherPw), "TEACHER"));
            }
            if (users.findByUsername("student1").isEmpty()) {
                AppUser s = new AppUser("student1", encoder.encode(studentPw), "STUDENT");
                s.setStudentId(2L);
                users.save(s);
            }
        };
    }
}
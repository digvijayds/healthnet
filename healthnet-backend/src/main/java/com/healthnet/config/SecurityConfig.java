package com.healthnet.config;
import com.healthnet.security.JwtAuthFilter;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.*;
import java.util.List;
@Configuration @EnableMethodSecurity
public class SecurityConfig implements WebMvcConfigurer {
  private final JwtAuthFilter jwtFilter;
  public SecurityConfig(JwtAuthFilter f){ this.jwtFilter=f; }
  // PasswordEncoder bean used by Spring Security for hashing user passwords.
  // BCrypt is a strong one-way hashing algorithm and should remain enabled
  // for production apps. Do not store plain text passwords in the database.
  @Bean public PasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }
  
  @Bean public AuthenticationManager authManager(AuthenticationConfiguration c) throws Exception { return c.getAuthenticationManager(); }
  
  @Bean public CorsConfigurationSource cors(){
    var c = new CorsConfiguration();
    c.setAllowedOrigins(List.of("*"));
    c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","PATCH","OPTIONS"));
    c.setAllowedHeaders(List.of("*"));
    var s = new UrlBasedCorsConfigurationSource(); s.registerCorsConfiguration("/**",c); return s;
  }
 
  @Bean public SecurityFilterChain chain(HttpSecurity http) throws Exception {
    http.csrf(c->c.disable()).cors(c->{})
      .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .authorizeHttpRequests(a -> a
        .requestMatchers("/api/v1/auth/**","/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll()
        .anyRequest().authenticated())
      .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }
}

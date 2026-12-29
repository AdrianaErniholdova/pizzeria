package sk.ukf.pizzeria.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.support.SessionFlashMapManager;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/auth/login",
                                "/auth/register",
                                "/error",
                                "/error/**",
                                "/pizzas/**",
                                "/css/**",
                                "/js/**",
                                "/images/**")
                        .permitAll()

                        .requestMatchers("/cook/**").hasRole("COOK")
                        .requestMatchers("/courier/**").hasRole("COURIER")
                        .requestMatchers("/cart/**", "/orders/**", "/profile/**").hasRole("CUSTOMER")

                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/auth/login")
                        .loginProcessingUrl("/auth/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/", true)
                        .failureHandler((request, response, exception) -> {
                            addFlashAttribute(request, response, "loginError");
                            response.sendRedirect("/auth/login");
                        })
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/error/forbidden")
                )
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessHandler((request, response, authentication) -> {
                            addFlashAttribute(request, response, "logoutSuccess");
                            response.sendRedirect("/auth/login");
                        })
                        .permitAll()
                )
                .build();
    }

    private void addFlashAttribute(HttpServletRequest request, HttpServletResponse response, String attributeName) {
        FlashMap flashMap = new FlashMap();
        flashMap.put(attributeName, true);
        new SessionFlashMapManager().saveOutputFlashMap(flashMap, request, response);
    }
}

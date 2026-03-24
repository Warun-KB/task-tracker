
    package com.kameron.task_tracker;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

    @Configuration
    public class SecurityConfig {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http
                    // 1. Disable CSRF so we can use POST/DELETE without tokens for now
                    .csrf(csrf -> csrf.disable())

                    // 2. Allow the H2 Console to show up in a frame
                    .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))

                    // 3. Define which URLs are public and which need a login
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/h2-console/**").permitAll() // Let H2 through!
                            .anyRequest().authenticated()                  // Keep /tasks locked
                    )

                    // 4. Use the standard login popup we saw earlier
                    .httpBasic(withDefaults());

            return http.build();
        }
    }


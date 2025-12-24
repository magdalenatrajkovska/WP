package mk.ukim.finki.wp.lab.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password("admin")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // w/o encryption
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // za site gosti prijateli i neprijateli
                        .requestMatchers("/", "/books", "/books/**", "/css/**", "/js/**", "/images/**").permitAll()

                        // admin onlyy
                        .requestMatchers(
                                "/books/add",
                                "/books/edit/**",
                                "/books/delete/**",
                                "/books/book-form/**"
                        ).hasRole("ADMIN")

                        // sve ostalo za svaki slucaj
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/books", true) // после login -> /books
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/books")
                        .permitAll()
                );

        return http.build();
    }
}

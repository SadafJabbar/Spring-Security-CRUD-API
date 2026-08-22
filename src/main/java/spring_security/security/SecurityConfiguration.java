package spring_security.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                                // GET → USER or ADMIN
                                auth.requestMatchers(HttpMethod.GET, "/api/v1/users/admin","/api/v1/users/admin/**")
                                .hasAnyRole("USER", "ADMIN")
                                // POST → ADMIN
                                .requestMatchers(HttpMethod.POST, "/api/v1/admin")
                                .permitAll()
                                // PUT → ADMIN
                                .requestMatchers(HttpMethod.PUT, "/api/v1/admin/**")
                                .hasRole("ADMIN")
                                // DELETE → ADMIN
                                .requestMatchers(HttpMethod.DELETE, "/api/v1/admin/**")
                                .hasRole("ADMIN")
                                .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {

        UserDetails user = User.builder()
                .username("user")
                .password("{noop}user123")
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }
}

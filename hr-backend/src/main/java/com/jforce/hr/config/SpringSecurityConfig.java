package com.jforce.hr.config;

import com.jforce.hr.security.JwtAuthenticationEntryPoint;
import com.jforce.hr.security.JwtAuthenticationFilter;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableMethodSecurity
@AllArgsConstructor
public class SpringSecurityConfig {

    private UserDetailsService userDetailsService;

    private JwtAuthenticationEntryPoint authenticationEntryPoint;

    private JwtAuthenticationFilter authenticationFilter;


    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize

                   /*    .requestMatchers(HttpMethod.GET,"/api/envanterler").hasAnyRole("ADMIN","INVENTORY")
                        .requestMatchers(HttpMethod.POST, "/api/envanterler").hasAnyRole("ADMIN","INVENTORY")
                        .requestMatchers(HttpMethod.PUT, "/api/envanterler").hasAnyRole("ADMIN","INVENTORY")
                        .requestMatchers(HttpMethod.DELETE, "/api/envanterler").hasAnyRole("ADMIN","INVENTORY")
                        .requestMatchers(HttpMethod.GET,"/api/personeller").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.POST, "/api/personeller").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.PUT, "/api/personeller").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.DELETE, "/api/personeller").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.GET,"/api/personel_Log_Infos").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.POST, "/api/personel_Log_Infos").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.PUT, "/api/personel_Log_Infos").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.DELETE, "/api/personel_Log_Infos").hasAnyRole("ADMIN","IK")
                        .requestMatchers(HttpMethod.GET,"/api/**").permitAll()*/
                        .requestMatchers("/api/auth/register").permitAll()
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()


                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        http.exceptionHandling( exception -> exception
                .authenticationEntryPoint(authenticationEntryPoint));

        http.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    /*  @Bean
    public UserDetailsService userDetailsService() {

        UserDetails oguzhan = User.builder()
                .username("oguzhan")
                .password(passwordEncoder().encode("1234"))
                .roles("INVENTORY")
                .build();

        UserDetails mehmet = User.builder()
                .username("mehmet")
                .password(passwordEncoder().encode("1234"))
                .roles("IK")
                .build();

        UserDetails admin =User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin"))
                .roles("ADMIN")
                .build();


        return new InMemoryUserDetailsManager(oguzhan, admin,mehmet);



    }
     */

}
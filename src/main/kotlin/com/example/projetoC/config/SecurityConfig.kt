package com.example.projetoC.config

import com.example.projetoC.features.users.service.JwtService
import com.example.projetoC.features.users.service.IUserService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

@Configuration
class SecurityConfig (
    private val jwtService: JwtService,
    private val userService: IUserService
) {

    @Bean
    fun jwtAuthenticationFilter(): JwtAuthenticationFilter {
        return JwtAuthenticationFilter(jwtService, userService)
    }



    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .sessionManagement {
                it.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            }
            .authorizeHttpRequests { auth ->
                auth
                    .requestMatchers(
                        "/v3/api-docs",
                        "/v3/api-docs/**",
                        "/swagger-ui.html",
                        "/swagger-ui",
                        "/swagger-ui/**",
                        "/swagger-ui/index.html",
                        "/swagger-resources/**",
                        "/webjars/**",
                        "/v3/api-docs.yaml",
                        "/configuration/**"
                    ).permitAll()
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                    .requestMatchers("/auth/login").permitAll()
                    .requestMatchers(HttpMethod.POST, "/users").permitAll()
                    .requestMatchers(HttpMethod.GET, "/users").hasAuthority("ROLE_SUPER_USER")
                    .requestMatchers(HttpMethod.GET, "/users/**").authenticated()
                    .requestMatchers(HttpMethod.PUT, "/users/**").authenticated()
                    .requestMatchers(HttpMethod.DELETE, "/users/**").authenticated()
                    .requestMatchers(HttpMethod.POST, "/institutions").authenticated()
                    .requestMatchers(HttpMethod.GET, "/institutions").hasAuthority("ROLE_SUPER_USER")
                    .requestMatchers(HttpMethod.GET, "/institutions/**").authenticated()
                    .requestMatchers(HttpMethod.PUT, "/institutions/**").authenticated()
                    .requestMatchers(HttpMethod.DELETE, "/institutions/**").hasAuthority("ROLE_SUPER_USER")
                    .requestMatchers(HttpMethod.GET, "/events").permitAll()
                    .requestMatchers(HttpMethod.POST, "/comments").authenticated()
                    .requestMatchers(HttpMethod.GET, "/comments").permitAll()
                    .requestMatchers(HttpMethod.GET, "/comments/**").authenticated()
                    .requestMatchers(HttpMethod.PUT, "/comments/**").authenticated()
                    .requestMatchers(HttpMethod.DELETE, "/comments/**").authenticated()
                    .anyRequest().authenticated()
            }
            .addFilterBefore(
                jwtAuthenticationFilter(),
                UsernamePasswordAuthenticationFilter::class.java
            )

        return http.build()
    }

    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration()
        configuration.allowedOrigins = listOf("*")
        configuration.allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD")
        configuration.allowedHeaders = listOf("*")
        configuration.allowCredentials = false

        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        return source
    }

}
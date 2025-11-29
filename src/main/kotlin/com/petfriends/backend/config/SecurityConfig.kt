package com.petfriends.backend.config

import org.springframework.context.annotation.Bean
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

class SecurityConfig (
    private val jwtAuthFilter: JwtAuthenticationFilter,
    private val userDetailsService: CustomUserDetailsService
    ) {

        @Bean
        fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {

            http.csrf { it.disable() }
                .authorizeHttpRequests {
                    it.requestMatchers("/auth/**").permitAll()
                        .anyRequest().authenticated()
                }
                .userDetailsService(userDetailsService)
                .sessionManagement {
                    it.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                }

            http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter::class.java)

            return http.build()
        }

        @Bean
        fun authenticationManager(config: AuthenticationConfiguration): AuthenticationManager =
            config.authenticationManager
}
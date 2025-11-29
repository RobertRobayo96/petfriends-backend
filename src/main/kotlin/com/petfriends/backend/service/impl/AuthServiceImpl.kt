package com.petfriends.backend.service.impl

import org.springframework.stereotype.Service

@Service
class AuthServiceImpl(
    private val repo: UserRepository,
    private val encoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val authManager: AuthenticationManager
) : AuthService {

    override fun register(request: RegisterRequest): AuthResponse {

        val user = User(
            email = request.email,
            password = encoder.encode(request.password),
            role = Role.USER
        )

        repo.save(user)

        val token = jwtService.generateToken(user.email)

        return AuthResponse(token)
    }

    override fun login(request: LoginRequest): AuthResponse {

        authManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        val token = jwtService.generateToken(request.email)

        return AuthResponse(token)
    }
}
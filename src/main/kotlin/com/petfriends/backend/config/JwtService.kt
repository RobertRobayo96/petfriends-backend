package com.petfriends.backend.config

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import io.jsonwebtoken.security.SignatureAlgorithm
import org.springframework.stereotype.Service
import java.util.*
import javax.crypto.SecretKey

@Service
class JwtService {

    private val key: SecretKey = Keys.hmacShaKeyFor(
        "MI_CLAVE_SECRETA_SUPER_LARGA_PARA_PETFRIENDS_1234567890".toByteArray()
    )

    fun generateToken(email: String): String {
        return Jwts.builder()
            .subject(email)
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24h
            .signWith(key)
            .compact()
    }

    fun extractEmail(token: String): String? {
        return try {
            val claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)

            claims.payload.subject
        } catch (e: Exception) {
            null
        }
    }

    fun isTokenValid(token: String, email: String): Boolean {
        val extracted = extractEmail(token)
        return extracted != null && extracted == email
    }

}
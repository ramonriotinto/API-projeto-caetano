package com.example.projetoC.features.auth.controller

import com.example.projetoC.features.auth.dto.LoginRequest
import com.example.projetoC.features.auth.dto.LoginResponse
import com.example.projetoC.features.users.exceptions.AuthenticationException
import com.example.projetoC.features.users.service.IUserService
import com.example.projetoC.features.users.service.JwtService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController (
    private val userService: IUserService,
    private val jwtService: JwtService,
    private val passwordEncoder: PasswordEncoder
) {

    @Operation(
        summary = "Login de usuário",
        description = "Autentica um usuário e retorna um token JWT",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Login realizado com sucesso",
                content = [Content(schema = Schema(implementation = LoginResponse::class))]
            ),
            ApiResponse(
                responseCode = "401",
                description = "Credenciais inválidas"
            )
        ]
    )
    @PostMapping("/login")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Any> {
        return try {
            val user = userService.authenticateUser(loginRequest.login, loginRequest.password)
            val token = jwtService.generateToken(user.login)

            ResponseEntity.ok(
                LoginResponse(
                    token = token,
                    name = user.name,
                    login = user.login,
                    id = user.id
                )
            )
        } catch (e: AuthenticationException) {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.message)
        }
    }

}
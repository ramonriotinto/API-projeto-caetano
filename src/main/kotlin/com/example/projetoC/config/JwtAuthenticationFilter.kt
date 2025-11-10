package com.example.projetoC.config

import com.example.projetoC.features.users.service.IUserService
import com.example.projetoC.features.users.service.JwtService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class JwtAuthenticationFilter(
    private val jwtService: JwtService,
    private val userService: IUserService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val requestURI = request.requestURI
        println("DEBUG: JwtAuthenticationFilter processando: $requestURI")
        val swaggerExclusions = listOf("/swagger-ui", "/v3/api-docs", "/webjars", "/swagger-resources")
        if (swaggerExclusions.any { requestURI.startsWith(it) }) {
            filterChain.doFilter(request, response)
            return
        }

        val authHeader = request.getHeader("Authorization")

        if (request.method == "OPTIONS") {
            filterChain.doFilter(request, response)
            return
        }

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            val token = authHeader.substring(7)

            try {
                if (jwtService.validateToken(token)) {
                    val login = jwtService.getLoginFromToken(token)
                    val user = userService.findByLogin(login)

                    if (user != null) {
                        val authorities = mutableListOf<SimpleGrantedAuthority>()
                        if (user.superUser) {
                            authorities.add(SimpleGrantedAuthority("ROLE_SUPER_USER"))
                        }
                        authorities.add(SimpleGrantedAuthority("ROLE_USER"))

                        val authentication = UsernamePasswordAuthenticationToken(
                            user.login,
                            null,
                            authorities
                        )
                        SecurityContextHolder.getContext().authentication = authentication
                    }
                }
            } catch (e: Exception) {
                logger.debug("Token JWT inválido: ${e.message}")
            }
        }

        filterChain.doFilter(request, response)
    }
}
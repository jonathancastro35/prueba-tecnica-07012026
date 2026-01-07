package back_clientes.clientes.security;

import back_clientes.clientes.repository.TokenBlacklistRepository;

import back_clientes.clientes.entity.User;
import back_clientes.clientes.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final TokenBlacklistRepository blacklistRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1️⃣ Leer header Authorization
        String authHeader = request.getHeader("Authorization");

        // 2️⃣ Si no hay token → sigue sin autenticar
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3️⃣ Extraer token
        String token = authHeader.substring(7);

        // 4️⃣ Verificar blacklist (logout)
        if (blacklistRepository.existsByToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // 5️⃣ Extraer email del token
        String email = jwtService.extractUsername(token);

        // 6️⃣ Si no está autenticado aún
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // 7️⃣ Buscar usuario en BD
            User user = userRepository.findByEmail(email).orElse(null);

            if (user != null) {

                // 8️⃣ Crear Authentication con ROLE_
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                List.of(new SimpleGrantedAuthority(
                                        "ROLE_" + user.getRole().name()
                                ))
                        );

                // 9️⃣ Guardar en contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // 🔟 Continuar filtro
        filterChain.doFilter(request, response);
    }
}



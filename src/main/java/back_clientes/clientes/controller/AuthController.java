package back_clientes.clientes.controller;

import back_clientes.clientes.dto.LoginDTO;
import back_clientes.clientes.dto.TokenDTO;
import back_clientes.clientes.entity.TokenBlacklist;
import back_clientes.clientes.entity.User;
import back_clientes.clientes.repository.TokenBlacklistRepository;
import back_clientes.clientes.service.UserService;
import back_clientes.clientes.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final TokenBlacklistRepository tokenBlacklistRepository;

    // ==============================
    // Login abierto
    // ==============================
    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody LoginDTO loginDTO) {

        // Autenticación
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword())
        );

        User user = userService.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Generar token
        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(new TokenDTO(token));
    }

    // ==============================
    // Logout abierto (token se invalida)
    // ==============================
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");

        TokenBlacklist blacklistedToken = TokenBlacklist.builder()
                .token(token)
                .expiredAt(LocalDateTime.now())
                .build();

        tokenBlacklistRepository.save(blacklistedToken);

        return ResponseEntity.noContent().build();
    }
}



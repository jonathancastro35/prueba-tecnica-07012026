package back_clientes.clientes.controller;

import back_clientes.clientes.dto.CreateUserDTO;
import back_clientes.clientes.dto.UserDTO;
import back_clientes.clientes.entity.Role;
import back_clientes.clientes.entity.User;
import back_clientes.clientes.mapper.UserMapper;
import back_clientes.clientes.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    // ==============================
    // Crear usuario (solo Admin)
    // ==============================
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO> createUser(@RequestBody CreateUserDTO dto) {
        User user = userService.create(dto);
        return ResponseEntity.ok(userMapper.toDto(user));
    }

    // ==============================
    // Listar todos los usuarios (solo Admin)
    // ==============================
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // ==============================
    // Listar usuarios por rol (solo Admin)
    // ==============================
    @GetMapping("/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDTO>> getUsersByRole(@PathVariable Role role) {
        List<UserDTO> users = userService.findByRole(role)
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // ==============================
    // Obtener usuario por id (Admin o propio usuario)
    // ==============================
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        return ResponseEntity.ok(userMapper.toDto(user));
    }

    // ==============================
    // Buscar usuario por email (Admin o propio usuario)
    // ==============================
    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN') or #email == authentication.principal.email")
    public ResponseEntity<UserDTO> getUserByEmail(@PathVariable String email) {
        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return ResponseEntity.ok(userMapper.toDto(user));
    }

    // ==============================
    // Actualizar usuario (solo Admin)
    // ==============================
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody CreateUserDTO dto) {
        User updatedUser = userService.update(id, dto);
        return ResponseEntity.ok(userMapper.toDto(updatedUser));
    }

    // ==============================
    // Eliminar usuario (solo Admin)
    // ==============================
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


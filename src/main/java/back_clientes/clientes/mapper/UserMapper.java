package back_clientes.clientes.mapper;

import back_clientes.clientes.dto.CreateUserDTO;
import back_clientes.clientes.dto.UserDTO;
import back_clientes.clientes.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Entidad → DTO
    public UserDTO toDto(User user) {
        if (user == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setEnabled(user.isEnabled());
        return dto;
    }

    // DTO → Entidad
    public User toEntity(CreateUserDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // recuerda: en servicio se encripta
        user.setRole(dto.getRole());
        user.setEnabled(true); // activo por defecto
        return user;
    }
}



package back_clientes.clientes.dto;

import back_clientes.clientes.entity.Role;
import lombok.Data;

@Data
public class CreateUserDTO {
    private String email;
    private String password;
    private Role role;
}


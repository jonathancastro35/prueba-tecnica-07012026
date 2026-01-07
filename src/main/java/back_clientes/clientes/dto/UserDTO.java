package back_clientes.clientes.dto;

import back_clientes.clientes.entity.Role;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private Role role;
    private boolean enabled;
}




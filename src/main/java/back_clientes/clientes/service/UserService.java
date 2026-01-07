package back_clientes.clientes.service;

import back_clientes.clientes.dto.CreateUserDTO;
import back_clientes.clientes.entity.Role;
import back_clientes.clientes.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User create(CreateUserDTO dto);

    List<User> findAll();

    List<User> findByRole(Role role);

    User findById(Long id);

    void delete(Long id);

    Optional<User> findByEmail(String email);
    User update(Long id, CreateUserDTO dto);// necesario para login
}



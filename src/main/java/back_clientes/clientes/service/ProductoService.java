package back_clientes.clientes.service;

import back_clientes.clientes.dto.CreateProductoDTO;
import back_clientes.clientes.entity.Producto;

import java.util.List;

public interface ProductoService {
    Producto create(CreateProductoDTO dto);
    List<Producto> findAll();
    Producto findById(Long id);
    Producto update(Long id, CreateProductoDTO dto);
    void delete(Long id);
}



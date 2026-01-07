package back_clientes.clientes.mapper;

import back_clientes.clientes.dto.CreateProductoDTO;
import back_clientes.clientes.dto.ProductoDTO;
import back_clientes.clientes.entity.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toEntity(CreateProductoDTO dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .precio(dto.getPrecio())
                .build();
    }

    public ProductoDTO toDto(Producto producto) {
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .precio(producto.getPrecio())
                .build();
    }
}




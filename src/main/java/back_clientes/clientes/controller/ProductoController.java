package back_clientes.clientes.controller;

import back_clientes.clientes.dto.CreateProductoDTO;
import back_clientes.clientes.dto.ProductoDTO;
import back_clientes.clientes.entity.Producto;
import back_clientes.clientes.mapper.ProductoMapper;
import back_clientes.clientes.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;
    private final ProductoMapper productoMapper;

    // ==============================
    // Admin CRUD completo
    // ==============================
    @PostMapping("/admin/productos")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductoDTO> create(@RequestBody CreateProductoDTO dto) {
        Producto producto = productoService.create(dto);
        return ResponseEntity.ok(productoMapper.toDto(producto));
    }

    @GetMapping("/admin/productos")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProductoDTO>> getAllAdmin() {
        List<ProductoDTO> productos = productoService.findAll()
                .stream()
                .map(productoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/admin/productos/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductoDTO> getByIdAdmin(@PathVariable Long id) {
        Producto producto = productoService.findById(id);
        return ResponseEntity.ok(productoMapper.toDto(producto));
    }

    @PutMapping("/admin/productos/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductoDTO> update(@PathVariable Long id, @RequestBody CreateProductoDTO dto) {
        Producto producto = productoService.update(id, dto);
        return ResponseEntity.ok(productoMapper.toDto(producto));
    }

    @DeleteMapping("/admin/productos/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ==============================
    // Empleado solo lectura
    // ==============================
    @GetMapping("/empleado/productos")
    @PreAuthorize("hasAnyRole('ADMIN','EMPLEADO')")
    public ResponseEntity<List<ProductoDTO>> getAllEmpleado() {
        List<ProductoDTO> productos = productoService.findAll()
                .stream()
                .map(productoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/empleado/productos/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','EMPLEADO')")
    public ResponseEntity<ProductoDTO> getByIdEmpleado(@PathVariable Long id) {
        Producto producto = productoService.findById(id);
        return ResponseEntity.ok(productoMapper.toDto(producto));
    }

    // ==============================
    // Cliente solo lectura
    // ==============================
    @GetMapping("/cliente/productos")
    @PreAuthorize("hasAnyRole('ADMIN','CLIENTE')")
    public ResponseEntity<List<ProductoDTO>> getAllCliente() {
        List<ProductoDTO> productos = productoService.findAll()
                .stream()
                .map(productoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/cliente/productos/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CLIENTE')")
    public ResponseEntity<ProductoDTO> getByIdCliente(@PathVariable Long id) {
        Producto producto = productoService.findById(id);
        return ResponseEntity.ok(productoMapper.toDto(producto));
    }
}


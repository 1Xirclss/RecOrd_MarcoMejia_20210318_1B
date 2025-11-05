package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.ProductosEntity;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.ProductosDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories.ProductosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductosServices {

    @Autowired
    ProductosRepository repoProductos;

    public List<ProductosDTO> obtenerTodo(){
        List<ProductosEntity> productos = repoProductos.findAll();
        List<ProductosDTO> dtos = productos.stream()
                .map(this::convertirAProductosDTO)
                .collect(Collectors.toList());
        return dtos;
    }

    public ProductosDTO obtenerPorId(Long id) {
        ProductosEntity producto = repoProductos.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con el id: " + id));
        return convertirAProductosDTO(producto);
    }

    public ProductosDTO convertirAProductosDTO(ProductosEntity entity){
        ProductosDTO dto = new ProductosDTO();
        dto.setProductoId(entity.getProductoId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        dto.setPrecio(entity.getPrecio());
        dto.setStock(entity.getStock());
        dto.setCategoria(entity.getCategoria());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }

    public ProductosEntity convertirAProductosEntity(ProductosDTO dto){
        ProductosEntity entity = new ProductosEntity();
        if (dto.getProductoId() != null) {
            entity.setProductoId(dto.getProductoId());
        }
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecio(dto.getPrecio());
        entity.setStock(dto.getStock());
        entity.setCategoria(dto.getCategoria());
        if (dto.getFechaCreacion() == null) {
            entity.setFechaCreacion(LocalDate.now());
        } else {
            entity.setFechaCreacion(dto.getFechaCreacion());
        }
        return entity;
    }

    public ProductosDTO crearProducto(ProductosDTO productoDTO){
        // El nombre debe ser único, ya que es un buen candidato para unicidad en productos
        if (repoProductos.existsByNombre(productoDTO.getNombre())){
            throw new RuntimeException("Ya existe un producto con el nombre: " + productoDTO.getNombre());
        }

        ProductosEntity producto = convertirAProductosEntity(productoDTO);
        producto.setFechaCreacion(LocalDate.now()); // Aseguramos la fecha de creación

        ProductosEntity productoGuardado = repoProductos.save(producto);
        return convertirAProductosDTO(productoGuardado);
    }

    public ProductosDTO actualizarProducto(Long id, ProductosDTO productoDTO){
        ProductosEntity productoExistente = repoProductos.findById(id)
                .orElseThrow(()-> new RuntimeException("Producto no encontrado con el id: " + id));

        // Validación de nombre único al actualizar (si el nombre ha cambiado)
        if (productoDTO.getNombre() != null &&
                !productoExistente.getNombre().equals(productoDTO.getNombre()) &&
                repoProductos.existsByNombre(productoDTO.getNombre())) {
            throw new RuntimeException("El nuevo nombre ya está registrado por otro producto.");
        }

        productoExistente.setNombre(productoDTO.getNombre());
        productoExistente.setDescripcion(productoDTO.getDescripcion());
        productoExistente.setPrecio(productoDTO.getPrecio());
        productoExistente.setStock(productoDTO.getStock());
        productoExistente.setCategoria(productoDTO.getCategoria());

        repoProductos.save(productoExistente);

        return convertirAProductosDTO(productoExistente);
    }

    public ProductosDTO actualizarParcialProducto(Long id, ProductosDTO productoDTO){
        ProductosEntity productoExistente = repoProductos.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con el id: " + id));

        // Validación de nombre único al actualizar parcialmente
        if (productoDTO.getNombre() != null &&
                !productoExistente.getNombre().equals(productoDTO.getNombre()) &&
                repoProductos.existsByNombre(productoDTO.getNombre())) {
            throw new RuntimeException("El nuevo nombre ya está registrado por otro producto.");
        }

        if (productoDTO.getNombre() != null){
            productoExistente.setNombre(productoDTO.getNombre());
        }
        if (productoDTO.getDescripcion() != null){
            productoExistente.setDescripcion(productoDTO.getDescripcion());
        }
        if (productoDTO.getPrecio() != null){
            productoExistente.setPrecio(productoDTO.getPrecio());
        }
        if (productoDTO.getStock() != null){
            productoExistente.setStock(productoDTO.getStock());
        }
        if (productoDTO.getCategoria() != null){
            productoExistente.setCategoria(productoDTO.getCategoria());
        }

        ProductosEntity productoGuardado = repoProductos.save(productoExistente);
        return convertirAProductosDTO(productoGuardado);
    }

    // Eliminar un producto
    public void eliminarProducto(Long id){
        ProductosEntity productoExistente = repoProductos.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));

        repoProductos.delete(productoExistente);
    }
}
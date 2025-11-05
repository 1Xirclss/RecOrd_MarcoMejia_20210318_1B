package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Controller;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.ProductosDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services.ProductosServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost")
@RestController
@RequestMapping("/apiProducto")
public class ProductosController {

    @Autowired
    ProductosServices acceso;

    // localhost:8080/apiProducto/datosProductos
    @GetMapping("/datosProductos")
    public ResponseEntity<List<ProductosDTO>> obtenerTodo() {
        List<ProductosDTO> productos = acceso.obtenerTodo();
        return ResponseEntity.ok(productos);
    }


    // localhost:8080/apiProducto/crearProducto
    @PostMapping("/crearProducto")
    public ResponseEntity<ProductosDTO> crearProducto(@Valid @RequestBody ProductosDTO productosDTO) {
        ProductosDTO productoCreado = acceso.crearProducto(productosDTO);
        return new ResponseEntity<>(productoCreado, HttpStatus.CREATED);
    }


    // localhost:8080/ap  iProducto/actualizarProducto/{id}
    @PutMapping("/actualizarProducto/{id}")
    public ResponseEntity<ProductosDTO> actualizarProducto(@PathVariable Long id, @Valid @RequestBody ProductosDTO productosDTO) {
        ProductosDTO productoActualizado = acceso.actualizarProducto(id, productosDTO);
        return ResponseEntity.ok(productoActualizado);
    }

    // localhost:8080/apiProducto/actualizarParcial/{id}
    @PatchMapping("/actualizarParcial/{id}")
    public ResponseEntity<ProductosDTO> actualizarParcialProducto(@PathVariable Long id, @RequestBody ProductosDTO productosDTO) {
        ProductosDTO productoActualizado = acceso.actualizarParcialProducto(id, productosDTO);
        return ResponseEntity.ok(productoActualizado);
    }

    // localhost:8080/apiProducto/eliminarProducto/{id}
    @DeleteMapping("/eliminarProducto/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        acceso.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}

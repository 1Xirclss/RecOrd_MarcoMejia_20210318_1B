package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Controller;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.PedidoDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services.PedidoServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost")
@RestController
@RequestMapping("/apiPedido")
public class PedidoController {

    @Autowired
    PedidoServices acceso;

    // localhost:8080/apiPedido/datosPedidos
    @GetMapping("/datosPedidos")
    public ResponseEntity<List<PedidoDTO>> obtenerTodo() {
        List<PedidoDTO> pedidos = acceso.obtenerTodo();
        return ResponseEntity.ok(pedidos);
    }

    // localhost:8080/apiPedido/crearPedido
    @PostMapping("/crearPedido")
    public ResponseEntity<PedidoDTO> crearPedido(@Valid @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO pedidoCreado = acceso.crearPedido(pedidoDTO);
        return new ResponseEntity<>(pedidoCreado, HttpStatus.CREATED);
    }

    // localhost:8080/apiPedido/actualizarPedido/{id}
    @PutMapping("/actualizarPedido/{id}")
    public ResponseEntity<PedidoDTO> actualizarPedido(@PathVariable Long id, @Valid @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO pedidoActualizado = acceso.actualizarPedido(id, pedidoDTO);
        return ResponseEntity.ok(pedidoActualizado);
    }


    // localhost:8080/apiPedido/actualizarParcial/{id}
    @PatchMapping("/actualizarParcial/{id}")
    public ResponseEntity<PedidoDTO> actualizarParcialPedido(@PathVariable Long id, @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO pedidoActualizado = acceso.actualizarParcialPedido(id, pedidoDTO);
        return ResponseEntity.ok(pedidoActualizado);
    }

    // localhost:8080/apiPedido/eliminarPedido/{id}
    @DeleteMapping("/eliminarPedido/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        acceso.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}

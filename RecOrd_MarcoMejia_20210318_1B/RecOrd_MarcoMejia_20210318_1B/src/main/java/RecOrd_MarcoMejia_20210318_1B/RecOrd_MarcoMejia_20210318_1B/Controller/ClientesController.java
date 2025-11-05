package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Controller;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.ClientesDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services.ClientesServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost")
@RestController
@RequestMapping("/apiCliente")
public class ClientesController {

    @Autowired
    ClientesServices acceso;

    // localhost:8080/apiCliente/datosClientes
    @GetMapping("/datosClientes")
    public ResponseEntity<List<ClientesDTO>> obtenerTodo() {
        List<ClientesDTO> clientes = acceso.obtenerTodo();
        return ResponseEntity.ok(clientes);
    }

    // localhost:8080/apiCliente/crearCliente
    @PostMapping("/crearCliente")
    public ResponseEntity<ClientesDTO> crearCliente(@Valid @RequestBody ClientesDTO clienteDTO) {
        ClientesDTO clienteCreado = acceso.crearCliente(clienteDTO);
        return new ResponseEntity<>(clienteCreado, HttpStatus.CREATED);
    }

    // localhost:8080/apiCliente/actualizarCliente/{id}
    @PutMapping("/actualizarCliente/{id}")
    public ResponseEntity<ClientesDTO> actualizarCliente(@PathVariable Long id, @Valid @RequestBody ClientesDTO clienteDTO) {
        ClientesDTO clienteActualizado = acceso.actualizarCliente(id, clienteDTO);
        return ResponseEntity.ok(clienteActualizado);
    }


    //localhost:8080/apiCliente/actualizarParcial/{id}
    @PatchMapping("/actualizarParcial/{id}")
    public ResponseEntity<ClientesDTO> actualizarParcialCliente(@PathVariable Long id, @RequestBody ClientesDTO clienteDTO) {
        ClientesDTO clienteActualizado = acceso.actualizarParcialCliente(id, clienteDTO);
        return ResponseEntity.ok(clienteActualizado);
    }

    // localhost:8080/apiCliente/eliminarCliente/{id}
    @DeleteMapping("/eliminarCliente/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        acceso.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}

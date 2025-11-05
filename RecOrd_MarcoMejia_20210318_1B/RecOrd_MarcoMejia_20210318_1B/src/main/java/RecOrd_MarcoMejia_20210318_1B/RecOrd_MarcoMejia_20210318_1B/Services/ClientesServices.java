package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.ClientesEntity;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.ClientesDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientesServices {

    @Autowired
    ClientesRepository repoClientes;

    public List<ClientesDTO> obtenerTodo(){
        List<ClientesEntity> clientes = repoClientes.findAll();
        List<ClientesDTO> dtos = clientes.stream()
                .map(this::convertirAClientesDTO)
                .collect(Collectors.toList());

        return dtos;
    }

    public ClientesDTO convertirAClientesDTO(ClientesEntity entity){
        ClientesDTO dto = new ClientesDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setFechaRegistro(entity.getFechaRegistro());
        dto.setActivo(entity.getActivo());
        return dto;
    }

    public ClientesEntity convertirAClientesEntity(ClientesDTO dto){
        ClientesEntity entity = new ClientesEntity();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        }
        entity.setNombre(dto.getNombre());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        if (dto.getFechaRegistro() == null) {
            entity.setFechaRegistro(LocalDate.now());
        } else {
            entity.setFechaRegistro(dto.getFechaRegistro());
        }
        entity.setActivo(dto.getActivo() != null ? dto.getActivo() : "S");
        return entity;
    }

    public ClientesDTO crearCliente(ClientesDTO clienteDTO){
        if (repoClientes.existsByEmail(clienteDTO.getEmail())){
            throw new RuntimeException("El correo ya está registrado");
        }

        ClientesEntity cliente = new ClientesEntity();
        cliente.setNombre(clienteDTO.getNombre());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefono(clienteDTO.getTelefono());
        cliente.setFechaRegistro(LocalDate.now());
        cliente.setActivo("S");

        ClientesEntity clienteGuardado = repoClientes.save(cliente);
        return convertirAClientesDTO(clienteGuardado);
    }

    public ClientesDTO actualizarCliente(Long id, ClientesDTO clienteDTO){
        ClientesEntity clienteExistente = repoClientes.findById(id)
                .orElseThrow(()-> new RuntimeException("Cliente no encontrado con el id: " + id));

        if (!clienteExistente.getEmail().equals(clienteDTO.getEmail()) && repoClientes.existsByEmail(clienteDTO.getEmail())) {
            throw new RuntimeException("El nuevo correo ya está registrado por otro cliente.");
        }

        clienteExistente.setNombre(clienteDTO.getNombre());
        clienteExistente.setEmail(clienteDTO.getEmail());
        clienteExistente.setTelefono(clienteDTO.getTelefono());
        clienteExistente.setActivo(clienteDTO.getActivo());

        repoClientes.save(clienteExistente);

        return convertirAClientesDTO(clienteExistente);
    }

    public ClientesDTO actualizarParcialCliente(Long id, ClientesDTO clienteDTO){
        ClientesEntity clienteExistente = repoClientes.findById(id)

                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el id: " + id));

        if (clienteDTO.getEmail() != null && !clienteExistente.getEmail().equals(clienteDTO.getEmail()) && repoClientes.existsByEmail(clienteDTO.getEmail())) {
            throw new RuntimeException("El nuevo correo ya está registrado por otro cliente");
        }

        if (clienteDTO.getNombre() != null){
            clienteExistente.setNombre(clienteDTO.getNombre());
        }
        if (clienteDTO.getEmail()!=null){
            clienteExistente.setEmail(clienteDTO.getEmail());
        }
        if (clienteDTO.getTelefono()!=null){
            clienteExistente.setTelefono(clienteDTO.getTelefono());
        }
        if (clienteDTO.getActivo()!=null){
            clienteExistente.setActivo(clienteDTO.getActivo());
        }

        ClientesEntity clienteGuardado = repoClientes.save(clienteExistente);
        return convertirAClientesDTO(clienteGuardado);
    }

    // Eliminar un cliente
    public void eliminarCliente(Long id){
        ClientesEntity clienteExistente = repoClientes.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));

        repoClientes.delete(clienteExistente);
    }
}
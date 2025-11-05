package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Services;

import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.ClientesEntity;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.PedidoEntity;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities.ProductosEntity;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO.PedidoDTO;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories.ClientesRepository;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories.PedidoRepository;
import RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Repositories.ProductosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServices {

    @Autowired
    PedidoRepository repoPedido;

    @Autowired
    ClientesRepository repoClientes;

    @Autowired
    ProductosRepository repoProductos;

    public List<PedidoDTO> obtenerTodo() {
        List<PedidoEntity> pedidos = repoPedido.findAll();
        return pedidos.stream()
                .map(this::convertirAPedidoDTO)
                .collect(Collectors.toList());
    }

    public PedidoDTO convertirAPedidoDTO(PedidoEntity entity) {
        PedidoDTO dto = new PedidoDTO();
        dto.setPedidoId(entity.getPedidoId());
        dto.setClienteId(entity.getCliente().getId());
        dto.setProductoId(entity.getProducto().getProductoId());
        dto.setCantidad(entity.getCantidad());
        dto.setEstado(entity.getEstado());
        dto.setTotal(entity.getTotal());
        return dto;
    }

    public PedidoEntity convertirAPedidoEntity(PedidoDTO dto) {
        PedidoEntity entity = new PedidoEntity();

        if (dto.getPedidoId() != null) {
            entity.setPedidoId(dto.getPedidoId());
        }

        ClientesEntity cliente = repoClientes.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + dto.getClienteId()));
        entity.setCliente(cliente);

        ProductosEntity producto = repoProductos.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + dto.getProductoId()));
        entity.setProducto(producto);

        entity.setCantidad(dto.getCantidad());
        entity.setFechaPedido(LocalDate.now());
        entity.setEstado(dto.getEstado() != null ? dto.getEstado() : "PENDIENTE");

        BigDecimal precioUnitario = producto.getPrecio();
        BigDecimal cantidadBD = new BigDecimal(dto.getCantidad());
        entity.setTotal(precioUnitario.multiply(cantidadBD));

        return entity;
    }

    public PedidoDTO crearPedido(PedidoDTO pedidoDTO) {
        PedidoEntity pedido = convertirAPedidoEntity(pedidoDTO);
        PedidoEntity pedidoGuardado = repoPedido.save(pedido);
        return convertirAPedidoDTO(pedidoGuardado);
    }

    public PedidoDTO actualizarPedido(Long id, PedidoDTO pedidoDTO) {
        PedidoEntity pedidoExistente = repoPedido.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con el id: " + id));

        ClientesEntity nuevoCliente = repoClientes.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));

        ProductosEntity nuevoProducto = repoProductos.findById(pedidoDTO.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + pedidoDTO.getProductoId()));

        pedidoExistente.setCliente(nuevoCliente);
        pedidoExistente.setProducto(nuevoProducto);
        pedidoExistente.setCantidad(pedidoDTO.getCantidad());
        pedidoExistente.setEstado(pedidoDTO.getEstado());

        BigDecimal precioUnitario = nuevoProducto.getPrecio();
        BigDecimal cantidadBD = new BigDecimal(pedidoDTO.getCantidad());
        pedidoExistente.setTotal(precioUnitario.multiply(cantidadBD));

        repoPedido.save(pedidoExistente);
        return convertirAPedidoDTO(pedidoExistente);
    }

    public PedidoDTO actualizarParcialPedido(Long id, PedidoDTO pedidoDTO) {
        PedidoEntity pedidoExistente = repoPedido.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con el id: " + id));

        boolean recalcularTotal = false;

        if (pedidoDTO.getClienteId() != null) {
            ClientesEntity nuevoCliente = repoClientes.findById(pedidoDTO.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));
            pedidoExistente.setCliente(nuevoCliente);
        }

        if (pedidoDTO.getProductoId() != null) {
            ProductosEntity nuevoProducto = repoProductos.findById(pedidoDTO.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + pedidoDTO.getProductoId()));
            pedidoExistente.setProducto(nuevoProducto);
            recalcularTotal = true;
        }

        if (pedidoDTO.getCantidad() != null) {
            pedidoExistente.setCantidad(pedidoDTO.getCantidad());
            recalcularTotal = true;
        }

        if (pedidoDTO.getEstado() != null) {
            pedidoExistente.setEstado(pedidoDTO.getEstado());
        }

        if (recalcularTotal) {
            ProductosEntity productoActual = pedidoExistente.getProducto();
            BigDecimal precioUnitario = productoActual.getPrecio();
            BigDecimal cantidadBD = new BigDecimal(pedidoExistente.getCantidad());
            pedidoExistente.setTotal(precioUnitario.multiply(cantidadBD));
        }

        PedidoEntity pedidoGuardado = repoPedido.save(pedidoExistente);
        return convertirAPedidoDTO(pedidoGuardado);
    }

    public void eliminarPedido(Long id) {
        PedidoEntity pedidoExistente = repoPedido.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));

        repoPedido.delete(pedidoExistente);
    }
}

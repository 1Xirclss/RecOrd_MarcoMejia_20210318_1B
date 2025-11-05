package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "PEDIDOS")
@Getter @Setter @ToString @EqualsAndHashCode
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @SequenceGenerator(name = "pedido_seq", sequenceName = "PEDIDO_SEQ", allocationSize = 1)
    @Column(name = "PEDIDO_ID")
    private Long pedidoId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENTE_ID")
    private ClientesEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCTO_ID")
    private ProductosEntity producto;

    @Column(name = "CANTIDAD")
    private Integer cantidad;

    @Column(name = "FECHA_PEDIDO")
    private LocalDate fechaPedido;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "TOTAL")
    private BigDecimal total;
}

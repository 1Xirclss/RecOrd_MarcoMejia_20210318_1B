package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@ToString @EqualsAndHashCode
@Getter @Setter
public class ProductosDTO {

    private Long productoId;

    @NotNull(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String nombre;

    @Size(max = 200, message = "La descripción no debe tener mas de  200 caracteres")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Size(max = 50, message = "La categoría no debe tener mas de  50 caracteres")
    private String categoria;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCreacion;
}
package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B.Models.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@ToString @EqualsAndHashCode
@Getter @Setter
public class ClientesDTO {

    private Long id;

    @NotNull(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "Nombre debe tener entre 2 y 100 caracteres")
    private String nombre;

    @NotNull(message = "El correo es obligatorio")
    @Size(max = 100, message = "El email no debe tener mas de 100 caracteres")
    private String email;

    @Size(max = 20, message = "El teléfono no debe tener mas de  20 caracteres")
    private String telefono;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaRegistro;

    private String activo;
}
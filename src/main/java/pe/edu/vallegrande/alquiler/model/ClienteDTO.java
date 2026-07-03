package pe.edu.vallegrande.alquiler.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDTO {
    private Long id;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombre;
    private String status;
}

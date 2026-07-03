package pe.edu.vallegrande.alquiler.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("alquiler")
public class Alquiler {

    @Id
    private Long id;
    private Long clienteId;
    private String dias;
    private LocalDate fechainicio;
    private String status;

    // Campo extra para mostrar datos del cliente (no se persiste)
    @Transient
    private ClienteDTO cliente;
}

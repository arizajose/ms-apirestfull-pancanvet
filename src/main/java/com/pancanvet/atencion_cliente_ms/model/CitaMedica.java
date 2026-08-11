package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "citas_medicas")
@Data // Genera getters, setters, toString, equals y hashCode automáticamente con Lombok
public class CitaMedica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paciente;
    private String medico;
    private LocalDateTime fechaHora;
    private String especialidad;
}

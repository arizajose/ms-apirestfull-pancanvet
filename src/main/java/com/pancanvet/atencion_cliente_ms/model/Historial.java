package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clinical_record")
@Data
public class Historial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clinical_record_id")
    private Long idHistorial;

    @Column(name = "clinical_record_diagnosis", columnDefinition = "TEXT")
    private String diagnostico;

    @Column(name = "clinical_record_treatment", columnDefinition = "TEXT")
    private String tratamientoRecetado;

    @Column(name = "clinical_record_weight")
    private Double pesoActual;

    @Column(name = "clinical_record_instructions", columnDefinition = "TEXT")
    private String indicacionesRecetasAlimentarias;

    //Relaciones
    //Relacion uno a uno: clave foránea uno a uno hacia la cita que generó este registro
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vet_appointment", nullable = false, unique = true)
    private Cita cita;


}

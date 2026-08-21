package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "vet_appointments")
@Data // Genera getters, setters, toString, equals y hashCode automáticamente con Lombok
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vet_appointment_id")
    private Long idCita;

    @Column(name = "vet_appointment_date")
    private LocalDate fecha;

    @Column(name = "vet_appointment_time")
    private LocalTime hora;

    @Column(name = "vet_appointment_description")
    private String motivo;

    @Column(name = "vet_appointment_status")
    private String estado; // AGENDADA, EN CURSO, COMPLETADA, CANCELADA

    //Relaciones
    //Relación muchos a uno: multiples citas pueden ser reservadas por un mismo cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Cliente cliente;

    //Relación muchos a uno: multiples citas pueden ser para la atención de una mascota
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false)
    private Mascota mascota;

    //Relación muchos a uno: multiples citas pueden ser llevadas por un veterinario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vet_id", nullable = false)
    private Veterinario veterinario;

    //Relación Uno a Uno: Cada cita genera exactamente una línea en el historial médico
    @OneToOne(mappedBy = "cita", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Historial historial;

}

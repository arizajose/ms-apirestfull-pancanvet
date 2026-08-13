package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "schedules")
@Data
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long idHorario;

    @Column(name = "vet_email", nullable = false, unique = true)
    private String emailVeterinario;

    @Column(name = "date", nullable = false)
    private LocalDate fecha;

    @Column(name = "start_time", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "end_time", nullable = false)
    private LocalTime horaFin;

    @Column(name = "schedule_status", nullable = false)
    private String estado; // "DISPONIBLE", "RESERVADO", "BLOQUEADO"

    //Relación muchos a uno: multiples horarios pueden pertenecer a un veterinario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vet_id", nullable = false)
    private Veterinario veterinario;

}

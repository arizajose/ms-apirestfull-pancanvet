package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "vets")
@Data
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vet_id")
    private Long idVeterinario;

    @Column(name = "vet_name")
    private String nombre;

    @Column(name = "vet_lastname")
    private String apellido;

    @Column(name = "vet_discipline")
    private String especialidad;

    @Column(name = "vet_phone")
    private String telefono;

    @Column(name = "vet_email",unique = true, nullable = false)
    private String email;

    //Relaciones
    // Relación logica uno a uno con sus credenciales de login a través del email
    @OneToOne
    @JoinColumn(name = "vet_email", referencedColumnName = "user_email", insertable = false, updatable = false)
    private Usuario usuario;

    //Relacion uno a muchos: Un veterinario atiende muchas citas
    @OneToMany(mappedBy = "veterinario", fetch = FetchType.LAZY)
    private List<Cita> citas;

    //Relacion uno a muchos: Un veterinario tiene varios horarios
    @OneToMany(mappedBy = "veterinario", fetch = FetchType.LAZY)
    private List<Horario> horarios;

}

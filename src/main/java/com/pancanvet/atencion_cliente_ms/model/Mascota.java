package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "pets")
@Data
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private Long idMascota;

    @Column(name = "pet_name")
    private String nombre;

    @Column(name = "pet_species")
    private String especie;

    @Column(name = "pet_breed")
    private String raza;

    @Column(name = "pet_age")
    private Integer edad;

    @Column(name = "pet_weight")
    private Double peso;

    //Relaciones
    //Relacion Muchos a Uno: Muchas mascotas pueden pertenecer a un solo Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Cliente cliente;

    //Relacion uno a muchos: Una mascota registra múltiples citas médicas en su vida
    @OneToMany(mappedBy = "mascota", fetch = FetchType.LAZY)
    private List<Cita> citas;


}

package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "customers")
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long idCliente;

    @Column(name = "customer_name")
    private String nombre;

    @Column(name = "customer_lastname")
    private String apellido;

    @Column(name = "customer_document_type")
    private String tipoDocumento;

    @Column(name = "customer_document_number")
    private String numeroDocumento;

    @Column(name = "customer_phone")
    private String telefono;

    @Column(name = "customer_email",unique = true, nullable = false)
    private String email;

    //Relaciones
    // Relación logica uno a uno con sus credenciales de login a través del email
    @OneToOne
    @JoinColumn(name = "customer_email", referencedColumnName = "user_email", insertable = false, updatable = false)
    private Usuario usuario;

    // Relación Uno a Muchos con Mascotas: Un cliente puede tener varias mascotas
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Mascota> mascotas;

    // Relación Uno a Muchos con Citas: Un cliente puede agendar múltiples citas
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cita> citas;


}

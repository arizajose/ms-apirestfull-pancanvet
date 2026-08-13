package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "admins")
@Data
public class Administrador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id")
    private Long idAdmin;

    @Column(name = "admin_name")
    private String nombre;

    @Column(name = "admin_lastname")
    private String apellido;

    @Column(name = "admin_document_type")
    private String tipoDocumento;

    @Column(name = "admin_document_number")
    private String numeroDocumento;

    @Column(name = "admin_phone")
    private String telefono;

    @Column(name = "admin_email", unique = true, nullable = false)
    private String email;

    //Relaciones
    //Relación logica uno a uno con sus credenciales de login a través del email
    @OneToOne
    @JoinColumn(name = "admin_email", referencedColumnName = "user_email", insertable = false, updatable = false)
    private Usuario usuario;

}

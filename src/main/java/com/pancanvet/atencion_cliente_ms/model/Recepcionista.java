package com.pancanvet.atencion_cliente_ms.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "receptionists")
@Data
public class Recepcionista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "receptionist_id")
    private Long idRecepcionista;

    @Column(name = "receptionist_name")
    private String nombre;

    @Column(name = "receptionist_lastname")
    private String apellido;

    @Column(name = "receptionist_document_type")
    private String tipoDocumento;

    @Column(name = "receptionist_document_number")
    private String numeroDocumento;

    @Column(name = "receptionist_phone")
    private String telefono;

    @Column(name = "receptionist_email", unique = true, nullable = false)
    private String email;

    //Relaciones
    // Relación logica uno a uno con sus credenciales de login a través del email
    @OneToOne
    @JoinColumn(name = "receptionist_email", referencedColumnName = "user_email", insertable = false, updatable = false)
    private Usuario usuario;


}

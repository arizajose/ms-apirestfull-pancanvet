package com.pancanvet.atencion_cliente_ms.repository;

import com.pancanvet.atencion_cliente_ms.model.Cita;
import com.pancanvet.atencion_cliente_ms.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    //Extends JPA Repository methods
}

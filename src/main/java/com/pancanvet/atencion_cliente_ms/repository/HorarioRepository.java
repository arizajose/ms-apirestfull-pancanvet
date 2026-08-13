package com.pancanvet.atencion_cliente_ms.repository;

import com.pancanvet.atencion_cliente_ms.model.Cita;
import com.pancanvet.atencion_cliente_ms.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioRepository extends JpaRepository<Horario, Long> {
    //Extends JPA Repository methods {
}

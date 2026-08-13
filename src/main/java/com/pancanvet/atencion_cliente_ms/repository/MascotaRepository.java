package com.pancanvet.atencion_cliente_ms.repository;

import com.pancanvet.atencion_cliente_ms.model.Cita;
import com.pancanvet.atencion_cliente_ms.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    //Extends JPA Repository methods {
}

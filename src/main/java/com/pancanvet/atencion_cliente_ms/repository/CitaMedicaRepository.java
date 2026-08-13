package com.pancanvet.atencion_cliente_ms.repository;

import com.pancanvet.atencion_cliente_ms.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaMedicaRepository extends JpaRepository<Cita, Long> {
    // Hereda todos los métodos CRUD estándar de JPA
}

package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Cita;

import java.util.List;
import java.util.Optional;

public interface CitaMedicaService {
    List<Cita> listarTodas();
    Optional<Cita> buscarPorId(Long id);
    Cita guardar(Cita cita);
    Cita actualizar(Long id, Cita cita);
    void eliminar(Long id);
}

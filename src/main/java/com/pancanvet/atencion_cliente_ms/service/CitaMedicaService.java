package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.CitaMedica;

import java.util.List;
import java.util.Optional;

public interface CitaMedicaService {
    List<CitaMedica> listarTodas();
    Optional<CitaMedica> buscarPorId(Long id);
    CitaMedica guardar(CitaMedica cita);
    CitaMedica actualizar(Long id, CitaMedica cita);
    void eliminar(Long id);
}

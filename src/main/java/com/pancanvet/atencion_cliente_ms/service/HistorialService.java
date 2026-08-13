package com.pancanvet.atencion_cliente_ms.service;


import com.pancanvet.atencion_cliente_ms.model.Historial;

import java.util.List;
import java.util.Optional;

public interface HistorialService {
    List<Historial> listarTodas();
    Optional<Historial> buscarPorId(Long id);
    Historial guardar(Historial historial);
    Historial actualizar(Long id, Historial historial);
    void eliminar(Long id);
}

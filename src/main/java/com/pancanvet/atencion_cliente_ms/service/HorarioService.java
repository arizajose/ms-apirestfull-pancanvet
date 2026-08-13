package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Historial;
import com.pancanvet.atencion_cliente_ms.model.Horario;

import java.util.List;
import java.util.Optional;

public interface HorarioService {
    List<Horario> listarTodas();
    Optional<Horario> buscarPorId(Long id);
    Horario guardar(Horario horario);
    Horario actualizar(Long id, Horario horario);
    void eliminar(Long id);

}

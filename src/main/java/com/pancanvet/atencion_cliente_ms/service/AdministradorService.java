package com.pancanvet.atencion_cliente_ms.service;



import com.pancanvet.atencion_cliente_ms.model.Administrador;

import java.util.List;
import java.util.Optional;

public interface AdministradorService {
    List<Administrador> listarTodas();
    Optional<Administrador> buscarPorId(Long id);
    Administrador guardar(Administrador administrador);
    Administrador actualizar(Long id, Administrador administrador);
    void eliminar(Long id);
}

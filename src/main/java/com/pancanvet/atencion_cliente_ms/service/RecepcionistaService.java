package com.pancanvet.atencion_cliente_ms.service;


import com.pancanvet.atencion_cliente_ms.model.Recepcionista;

import java.util.List;
import java.util.Optional;

public interface RecepcionistaService {

    List<Recepcionista> listarTodas();
    Optional<Recepcionista> buscarPorId(Long id);
    Recepcionista guardar(Recepcionista recepcionista);
    Recepcionista actualizar(Long id, Recepcionista recepcionista);
    void eliminar(Long id);
}

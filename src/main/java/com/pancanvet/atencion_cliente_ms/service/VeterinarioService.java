package com.pancanvet.atencion_cliente_ms.service;


import com.pancanvet.atencion_cliente_ms.model.Veterinario;

import java.util.List;
import java.util.Optional;

public interface VeterinarioService {
    List<Veterinario> listarTodas();

    Optional<Veterinario> buscarPorId(Long id);

    Veterinario guardar(Veterinario veterinario);

    Veterinario actualizar(Long id, Veterinario veterinario);

    void eliminar(Long id);

}

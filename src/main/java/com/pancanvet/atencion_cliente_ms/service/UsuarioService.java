package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Recepcionista;
import com.pancanvet.atencion_cliente_ms.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    //CRUD methods
    List<Usuario> listarTodas();
    Optional<Usuario> buscarPorId(Long id);
    Usuario guardar(Usuario user, Object usertype);
    Usuario actualizar(Long id, Usuario user);
    void eliminar(Long id);
}

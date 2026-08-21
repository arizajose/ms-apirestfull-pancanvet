package com.pancanvet.atencion_cliente_ms.controller;


import com.pancanvet.atencion_cliente_ms.model.Usuario;
import com.pancanvet.atencion_cliente_ms.service.UsuarioService;
import com.pancanvet.atencion_cliente_ms.utils.RegistroUsuarioDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;


    // 1. CREATE (registro con rol dinámico)
    @PostMapping("/create")
    public ResponseEntity<?> crearUsuario(@RequestBody RegistroUsuarioDto dto) {
        try {
            Usuario nuevoUsuario = usuarioService.guardar(dto.getUsuario(), dto.getDataEspecifica());
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    // 2. READ (Todos y por ID)

    @GetMapping("/all")
    public List<Usuario> obtenerTodos() {
        return usuarioService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        try {
            Usuario actualizado = usuarioService.actualizar(id, usuario);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarUsuario(@PathVariable Long id) {
        try {
            usuarioService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

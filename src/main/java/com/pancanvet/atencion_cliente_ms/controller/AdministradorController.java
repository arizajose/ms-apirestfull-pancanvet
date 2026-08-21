package com.pancanvet.atencion_cliente_ms.controller;

import com.pancanvet.atencion_cliente_ms.model.Administrador;
import com.pancanvet.atencion_cliente_ms.service.AdministradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
public class AdministradorController {

    @Autowired
    private AdministradorService administradorService;

    // 1. CREATE
    @PostMapping("/create")
    public Administrador crearAdministrador(@RequestBody Administrador administrador) {
        return administradorService.guardar(administrador);
    }

    // 2. READ (Todos y por ID)
    @GetMapping("/all")
    public List<Administrador> obtenerTodos() {
        return administradorService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Administrador> obtenerPorId(@PathVariable Long id) {
        return administradorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Administrador> actualizarAdministrador(@PathVariable Long id, @RequestBody Administrador detallesAdministrador) {
        try {
            Administrador actualizado = administradorService.actualizar(id, detallesAdministrador);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarAdministrador(@PathVariable Long id) {
        try {
            administradorService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

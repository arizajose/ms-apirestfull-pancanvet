package com.pancanvet.atencion_cliente_ms.controller;


import com.pancanvet.atencion_cliente_ms.model.Veterinario;
import com.pancanvet.atencion_cliente_ms.service.VeterinarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;

    // 1. CREATE
    @PostMapping("/create")
    public Veterinario crearVeterinario(@RequestBody Veterinario veterinario) {
        return veterinarioService.guardar(veterinario);
    }

    // 2. READ (Todos y por ID)
    @GetMapping("/all")
    public List<Veterinario> obtenerTodos() {
        return veterinarioService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Veterinario> obtenerPorId(@PathVariable Long id) {
        return veterinarioService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Veterinario> actualizarVeterinario(@PathVariable Long id, @RequestBody Veterinario veterinario) {
        try {
            Veterinario actualizado = veterinarioService.actualizar(id, veterinario);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarVeterinario(@PathVariable Long id) {
        try {
            veterinarioService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

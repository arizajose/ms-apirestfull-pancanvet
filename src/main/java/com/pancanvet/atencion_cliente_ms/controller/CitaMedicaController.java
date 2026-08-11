package com.pancanvet.atencion_cliente_ms.controller;

import com.pancanvet.atencion_cliente_ms.model.CitaMedica;
import com.pancanvet.atencion_cliente_ms.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService service;

    // 1. CREATE
    @PostMapping
    public CitaMedica crearCita(@RequestBody CitaMedica cita) {
        return service.guardar(cita);
    }

    // 2. READ (Todos y por ID)
    @SuppressWarnings("rawtypes")
    @GetMapping
    public List<CitaMedica> obtenerTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedica> obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<CitaMedica> actualizarCita(@PathVariable Long id, @RequestBody CitaMedica detallesCita) {
        try {
            CitaMedica actualizada = service.actualizar(id, detallesCita);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE
    @SuppressWarnings("rawtypes")
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarCita(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

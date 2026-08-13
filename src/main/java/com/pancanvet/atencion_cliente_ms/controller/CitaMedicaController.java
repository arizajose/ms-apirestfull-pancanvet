package com.pancanvet.atencion_cliente_ms.controller;

import com.pancanvet.atencion_cliente_ms.model.Cita;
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
    public Cita crearCita(@RequestBody Cita cita) {
        return service.guardar(cita);
    }

    // 2. READ (Todos y por ID)
    @SuppressWarnings("rawtypes")
    @GetMapping
    public List<Cita> obtenerTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizarCita(@PathVariable Long id, @RequestBody Cita detallesCita) {
        try {
            Cita actualizada = service.actualizar(id, detallesCita);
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

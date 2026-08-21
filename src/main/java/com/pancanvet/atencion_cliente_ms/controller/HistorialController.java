package com.pancanvet.atencion_cliente_ms.controller;


import com.pancanvet.atencion_cliente_ms.model.Historial;
import com.pancanvet.atencion_cliente_ms.service.HistorialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/historiales")
public class HistorialController {

    @Autowired
    private HistorialService historialService;

    // 1. CREATE
    @PostMapping("/create")
    public Historial crearHistorial(@RequestBody Historial historial) {
        return historialService.guardar(historial);
    }

    // 2. READ (Todos y por ID)
    @GetMapping("/all")
    public List<Historial> obtenerTodos() {
        return historialService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Historial> obtenerPorId(@PathVariable Long id) {
        return historialService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Historial> actualizarHistorial(@PathVariable Long id, @RequestBody Historial detallesHistorial) {
        try {
            Historial actualizado = historialService.actualizar(id, detallesHistorial);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarHistorial(@PathVariable Long id) {
        try {
            historialService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

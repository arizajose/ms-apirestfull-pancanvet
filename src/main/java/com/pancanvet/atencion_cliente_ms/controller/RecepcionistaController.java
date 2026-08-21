package com.pancanvet.atencion_cliente_ms.controller;

import com.pancanvet.atencion_cliente_ms.model.Historial;
import com.pancanvet.atencion_cliente_ms.model.Recepcionista;
import com.pancanvet.atencion_cliente_ms.service.HistorialService;
import com.pancanvet.atencion_cliente_ms.service.RecepcionistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recepcionistas")
public class RecepcionistaController {


    @Autowired
    private RecepcionistaService recepcionistaService;

    // 1. CREATE
    @PostMapping("/create")
    public Recepcionista crearRecepcionista(@RequestBody Recepcionista recepcionista) {
        return recepcionistaService.guardar(recepcionista);
    }

    // 2. READ (Todos y por ID)
    @GetMapping("/all")
    public List<Recepcionista> obtenerTodos() {
        return recepcionistaService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Recepcionista> obtenerPorId(@PathVariable Long id) {
        return recepcionistaService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Recepcionista> actualizarRecepcionista(@PathVariable Long id, @RequestBody Recepcionista detallesRecepcionista) {
        try {
            Recepcionista actualizado = recepcionistaService.actualizar(id, detallesRecepcionista);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarRecepcionista(@PathVariable Long id) {
        try {
            recepcionistaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

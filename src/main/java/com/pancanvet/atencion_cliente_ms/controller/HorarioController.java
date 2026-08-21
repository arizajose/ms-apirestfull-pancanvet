package com.pancanvet.atencion_cliente_ms.controller;

import com.pancanvet.atencion_cliente_ms.model.Horario;
import com.pancanvet.atencion_cliente_ms.service.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    // 1. CREATE
    @PostMapping("/create")
    public Horario crearHorario(@RequestBody Horario horario) {
        return horarioService.guardar(horario);
    }

    // 2. READ (Todos y por ID)
    @GetMapping("/all")
    public List<Horario> obtenerTodos() {
        return horarioService.listarTodas();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Horario> obtenerPorId(@PathVariable Long id) {
        return horarioService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // 3. UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Horario> actualizarHorario(@PathVariable Long id, @RequestBody Horario horario) {
        try {
            Horario actualizado = horarioService.actualizar(id, horario);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity eliminarHorario(@PathVariable Long id) {
        try {
            horarioService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

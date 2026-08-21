package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Historial;
import com.pancanvet.atencion_cliente_ms.repository.HistorialRepository;
import com.pancanvet.atencion_cliente_ms.repository.HorarioRepository;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HistorialServiceImpl implements HistorialService {

    @Autowired
    private HistorialRepository historialRepository;

    @Override
    public List<Historial> listarTodas() {
        return historialRepository.findAll();
    }

    @Override
    public Optional<Historial> buscarPorId(Long id) {
        return historialRepository.findById(id);
    }

    @Override
    public Historial guardar(Historial historial) {
        return historialRepository.save(historial);
    }

    @Override
    public Historial actualizar(Long id, Historial historial) {
        return historialRepository.findById(id).map(historialMod -> {
            historialMod.setDiagnostico(historial.getDiagnostico());
            historialMod.setTratamientoRecetado(historial.getTratamientoRecetado());
            historialMod.setPesoActual(historial.getPesoActual());
            historialMod.setIndicacionesRecetasAlimentarias(historial.getIndicacionesRecetasAlimentarias());
            return historialRepository.save(historialMod);
        }).orElseThrow(() -> new RuntimeException("Historial no encontrada con id: " + id));

    }

    @Override
    public void eliminar(Long id) {
     historialRepository.deleteById(id);
    }
}

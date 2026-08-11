package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.CitaMedica;
import com.pancanvet.atencion_cliente_ms.repository.CitaMedicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {
    @Autowired
    private CitaMedicaRepository repository;

    @Override
    public List<CitaMedica> listarTodas() {
        return repository.findAll();
    }

    @Override
    public Optional<CitaMedica> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public CitaMedica guardar(CitaMedica cita) {
        return repository.save(cita);
    }

    @Override
    public CitaMedica actualizar(Long id, CitaMedica citaDetalles) {
        return repository.findById(id).map(cita -> {
            cita.setPaciente(citaDetalles.getPaciente());
            cita.setMedico(citaDetalles.getMedico());
            cita.setFechaHora(citaDetalles.getFechaHora());
            cita.setEspecialidad(citaDetalles.getEspecialidad());
            return repository.save(cita);
        }).orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

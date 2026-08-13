package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Cita;
import com.pancanvet.atencion_cliente_ms.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {
    @Autowired
    private CitaRepository repository;

    @Override
    public List<Cita> listarTodas() {
        return repository.findAll();
    }

    @Override
    public Optional<Cita> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Cita guardar(Cita cita) {
        return repository.save(cita);
    }

    @Override
    public Cita actualizar(Long id, Cita citaDetalles) {
        return repository.findById(id).map(cita -> {
            cita.setMascota(citaDetalles.getMascota());
            cita.setVeterinario(citaDetalles.getVeterinario());
            cita.setFecha(citaDetalles.getFecha());
            cita.setHora(citaDetalles.getHora());
            cita.setMotivo(citaDetalles.getMotivo());
            return repository.save(cita);
        }).orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

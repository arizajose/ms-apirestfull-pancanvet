package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Horario;
import com.pancanvet.atencion_cliente_ms.repository.HorarioRepository;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class HorarioServiceImpl implements HorarioService {

    @Autowired
    private HorarioRepository horarioRepository;

    @Override
    public List<Horario> listarTodas() {
        return horarioRepository.findAll();
    }

    @Override
    public Optional<Horario> buscarPorId(Long id) {
        return horarioRepository.findById(id);
    }

    @Override
    public Horario guardar(Horario horario) {
        return horarioRepository.save(horario);
    }

    @Override
    public Horario actualizar(Long id, Horario horario) {
        return horarioRepository.findById(id).map(horarioMod -> {
            horarioMod.setFecha(horario.getFecha());
            horarioMod.setHoraInicio(horario.getHoraInicio());
            horarioMod.setHoraFin(horario.getHoraFin());
            horarioMod.setEstado(horario.getEstado());
            return horarioRepository.save(horarioMod);
            }).orElseThrow(() -> new RuntimeException("Horario no encontrada con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        horarioRepository.deleteById(id);
    }
}

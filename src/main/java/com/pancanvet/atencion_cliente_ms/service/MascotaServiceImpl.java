package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Mascota;
import com.pancanvet.atencion_cliente_ms.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaServiceImpl implements MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Override
    public List<Mascota> listarTodas() {
        return mascotaRepository.findAll();
    }

    @Override
    public Optional<Mascota> buscarPorId(Long id) {
        return mascotaRepository.findById(id);
    }

    @Override
    public Mascota guardar(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    @Override
    public Mascota actualizar(Long id, Mascota mascota) {
        return mascotaRepository.findById(id).map(petMod -> {
            petMod.setNombre(mascota.getNombre());
            petMod.setEspecie(mascota.getEspecie());
            petMod.setRaza(mascota.getRaza());
            petMod.setEdad(mascota.getEdad());
            petMod.setPeso(mascota.getPeso());
            return mascotaRepository.save(petMod);
        }).orElseThrow(() -> new RuntimeException("Mascota no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
    mascotaRepository.deleteById(id);
    }
}

package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Veterinario;
import com.pancanvet.atencion_cliente_ms.repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeterinarioServiceImpl implements VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;
    @Override
    public List<Veterinario> listarTodas() {
        return veterinarioRepository.findAll();
    }

    @Override
    public Optional<Veterinario> buscarPorId(Long id) {
        return veterinarioRepository.findById(id);
    }

    @Override
    public Veterinario guardar(Veterinario veterinario) {
        return veterinarioRepository.save(veterinario);
    }

    @Override
    public Veterinario actualizar(Long id, Veterinario veterinario) {
        return veterinarioRepository.findById(id).map(vetMod -> {
            vetMod.setNombre(veterinario.getNombre());
            vetMod.setApellido(veterinario.getApellido());
            vetMod.setEspecialidad(veterinario.getEspecialidad());
            vetMod.setTelefono(veterinario.getTelefono());
            return veterinarioRepository.save(vetMod);
        }).orElseThrow(() -> new RuntimeException("Veterinario no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
     veterinarioRepository.deleteById(id);
    }
}

package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Recepcionista;
import com.pancanvet.atencion_cliente_ms.repository.RecepcionistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecepcionistaServiceImpl implements RecepcionistaService {

    @Autowired
    private RecepcionistaRepository recepcionistaRepository;

    @Override
    public List<Recepcionista> listarTodas() {
        return recepcionistaRepository.findAll();
    }

    @Override
    public Optional<Recepcionista> buscarPorId(Long id) {
        return recepcionistaRepository.findById(id);
    }

    @Override
    public Recepcionista guardar(Recepcionista recepcionista) {
        return recepcionistaRepository.save(recepcionista);
    }

    @Override
    public Recepcionista actualizar(Long id, Recepcionista recepcionista) {
        return recepcionistaRepository.findById(id).map(recepMod -> {
            recepMod.setNombre(recepcionista.getNombre());
            recepMod.setApellido(recepcionista.getApellido());
            recepMod.setTipoDocumento(recepcionista.getTipoDocumento());
            recepMod.setNumeroDocumento(recepcionista.getNumeroDocumento());
            recepMod.setTelefono(recepcionista.getTelefono());
            return recepcionistaRepository.save(recepMod);
        }).orElseThrow(() -> new RuntimeException("Recepcionista no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        recepcionistaRepository.deleteById(id);
    }
}

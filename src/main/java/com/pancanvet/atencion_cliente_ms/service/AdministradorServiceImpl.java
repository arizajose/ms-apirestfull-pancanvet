package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Administrador;
import com.pancanvet.atencion_cliente_ms.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class AdministradorServiceImpl implements AdministradorService {

    @Autowired
    private AdministradorRepository administradorRepository;
    @Override
    public List<Administrador> listarTodas() {
        return administradorRepository.findAll();
    }

    @Override
    public Optional<Administrador> buscarPorId(Long id) {
        return administradorRepository.findById(id);
    }

    @Override
    public Administrador guardar(Administrador administrador) {
        return administradorRepository.save(administrador);
    }

    @Override
    public Administrador actualizar(Long id, Administrador administrador) {
        return administradorRepository.findById(id).map(adminMod -> {
            adminMod.setNombre(administrador.getNombre());
            adminMod.setApellido(administrador.getApellido());
            adminMod.setTipoDocumento(administrador.getTipoDocumento());
            adminMod.setNumeroDocumento(administrador.getNumeroDocumento());
            adminMod.setTelefono(administrador.getTelefono());
            return administradorRepository.save(adminMod);
        }).orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
     administradorRepository.deleteById(id);
    }
}

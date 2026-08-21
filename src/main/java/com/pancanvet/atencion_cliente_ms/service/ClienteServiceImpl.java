package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.Cliente;
import com.pancanvet.atencion_cliente_ms.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;
    @Override
    public List<Cliente> listarTodas() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizar(Long id, Cliente cliente) {
        return clienteRepository.findById(id).map(clienteMod -> {
            clienteMod.setNombre(cliente.getNombre());
            clienteMod.setApellido(cliente.getApellido());
            clienteMod.setTipoDocumento(cliente.getTipoDocumento());
            clienteMod.setNumeroDocumento(cliente.getNumeroDocumento());
            clienteMod.setTelefono(cliente.getTelefono());
            return clienteRepository.save(clienteMod);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));

    }

    @Override
    public void eliminar(Long id) {
         clienteRepository.deleteById(id);
    }
}

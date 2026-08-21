package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.*;
import com.pancanvet.atencion_cliente_ms.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private AdministradorRepository administradorRepository;
    @Autowired
    private VeterinarioRepository veterinarioRepository;
    @Autowired
    private RecepcionistaRepository recepcionistaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public List<Usuario> listarTodas() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional
    public Usuario guardar(Usuario user, Object usertype) {
        //Email validation
        usuarioRepository.findByEmail(user.getEmail()).ifPresent(
                userValidation -> {
                    throw new RuntimeException("El email ya está registrado");
                }
        );
        //Save User data
        Usuario userSave = usuarioRepository.save(user);
        //Save User type data
        if (user.getRol() != null) {
            switch (user.getRol()) {
                case "CLIENTE" -> {
                    // Convertimos explícitamente el mapa genérico a la clase Cliente
                    Cliente cliente = objectMapper.convertValue(usertype, Cliente.class);
                    cliente.setNombre(user.getName());
                    cliente.setApellido(user.getLastname());
                    cliente.setEmail(user.getEmail());
                    clienteRepository.save(cliente);
                }
                case "ADMINISTRADOR" -> {
                    // Convertimos explícitamente el mapa genérico a la clase Administrador
                    Administrador admin = objectMapper.convertValue(usertype, Administrador.class);
                    admin.setNombre(user.getName());
                    admin.setApellido(user.getLastname());
                    admin.setEmail(user.getEmail());
                    administradorRepository.save(admin);
                }
                case "VETERINARIO" -> {
                    // Convertimos explícitamente el mapa genérico a la clase Veterinario
                    Veterinario vet = objectMapper.convertValue(usertype, Veterinario.class);
                    vet.setNombre(user.getName());
                    vet.setApellido(user.getLastname());
                    vet.setEmail(user.getEmail());
                    veterinarioRepository.save(vet);
                }
                case "RECEPCIONISTA" -> {
                    // Convertimos explícitamente el mapa genérico a la clase Recepcionista
                    Recepcionista recep = objectMapper.convertValue(usertype, Recepcionista.class);
                    recep.setNombre(user.getName());
                    recep.setApellido(user.getLastname());
                    recep.setEmail(user.getEmail());
                    recepcionistaRepository.save(recep);
                }
                default -> throw new RuntimeException("Rol no válido");
            }
        }
        return userSave;
    }

    @Override
    public Usuario actualizar(Long id, Usuario user) {
        //Email validation
        usuarioRepository.findByEmail(user.getEmail())
                .ifPresent(existingUser -> {
                    if (!existingUser.getId().equals(id)) {
                        throw new RuntimeException("El email ya está registrado por otro usuario");
                    }
                });
        //Password updated
        return usuarioRepository.findById(id).map(userMod -> {
            userMod.setName(user.getName());
            userMod.setPassword(user.getPassword());
            return usuarioRepository.save(userMod);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

}

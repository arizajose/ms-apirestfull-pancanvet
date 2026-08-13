package com.pancanvet.atencion_cliente_ms.service;

import com.pancanvet.atencion_cliente_ms.model.*;
import com.pancanvet.atencion_cliente_ms.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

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
        if(user.getRol() != null){
            switch (user.getRol()) {
                case "CLIENTE" -> {
                    if (usertype instanceof Cliente cliente) {
                        cliente.setNombre(user.getName());
                        cliente.setApellido(user.getLastname());
                        cliente.setEmail(user.getEmail());
                        clienteRepository.save(cliente);
                    }
                }
                case "ADMINISTRADOR" -> {
                    if (usertype instanceof Administrador admin) {
                        admin.setNombre(user.getName());
                        admin.setApellido(user.getLastname());
                        admin.setEmail(user.getEmail());
                        administradorRepository.save(admin);
                    }
                }
                case "VETERINARIO" -> {
                    if (usertype instanceof Veterinario vet) {
                        vet.setNombre(user.getName());
                        vet.setApellido(user.getLastname());
                        vet.setEmail(user.getEmail());
                        veterinarioRepository.save(vet);
                    }
                }
                case "RECEPCIONISTA" -> {
                    if (usertype instanceof Recepcionista recep) {
                        recep.setNombre(user.getName());
                        recep.setApellido(user.getLastname());
                        recep.setEmail(user.getEmail());
                        recepcionistaRepository.save(recep);
                    }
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

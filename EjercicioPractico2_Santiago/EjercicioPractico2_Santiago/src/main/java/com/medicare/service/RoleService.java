package com.medicare.service;

import com.medicare.domain.Role;
import com.medicare.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> listarTodos() {
        return roleRepository.findAll();
    }

    public Role buscarPorId(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado con id: " + id));
    }

    public Role crear(Role role) {
        if (roleRepository.existsByNombre(role.getNombre())) {
            throw new IllegalArgumentException("Ya existe un rol con el nombre: " + role.getNombre());
        }
        return roleRepository.save(role);
    }

    public Role actualizar(Long id, Role datos) {
        Role existente = buscarPorId(id);
        if (!existente.getNombre().equals(datos.getNombre())
                && roleRepository.existsByNombre(datos.getNombre())) {
            throw new IllegalArgumentException("Ya existe un rol con el nombre: " + datos.getNombre());
        }
        existente.setNombre(datos.getNombre());
        return roleRepository.save(existente);
    }

    public void eliminar(Long id) {
        roleRepository.deleteById(id);
    }
}

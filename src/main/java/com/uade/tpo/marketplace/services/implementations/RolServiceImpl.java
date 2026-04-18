package com.uade.tpo.marketplace.services.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Rol;
import com.uade.tpo.marketplace.entity.RoleName;
import com.uade.tpo.marketplace.exceptions.ResourceNotFoundException;
import com.uade.tpo.marketplace.repository.RolRepository;
import com.uade.tpo.marketplace.services.interfaces.RolService;

@Service
public class RolServiceImpl implements RolService {
    @Autowired
    private RolRepository rolRepository;

    @Override
    public Rol getRolByName(RoleName name) {
        return rolRepository.findByRolName(name)
                .orElseThrow(
                        () -> new ResourceNotFoundException("El rol " + name + " no está configurado en el sistema."));
    }

    @Override
    public void seedRoles() {
        if (rolRepository.count() == 0) {
            Rol admin = new Rol();
            admin.setRolName(RoleName.ROLE_VENDEDOR);
            Rol user = new Rol();
            user.setRolName(RoleName.ROLE_COMPRADOR);
            rolRepository.save(admin);
            rolRepository.save(user);
        }
    }
}

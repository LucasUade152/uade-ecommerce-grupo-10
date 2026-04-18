package com.uade.tpo.marketplace.services.interfaces;

import com.uade.tpo.marketplace.entity.Rol;
import com.uade.tpo.marketplace.entity.RoleName;

public interface RolService {
    Rol getRolByName(RoleName name);
    void seedRoles();
}

package org.gestup.backend.controller;

import org.gestup.backend.dto.RoleDTO;
import org.gestup.backend.dto.request.CreateRoleRequest;
import org.gestup.backend.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public RoleDTO create(@RequestBody CreateRoleRequest request) {
        return this.roleService.create(request);
    }

    @DeleteMapping("/{roleId}")
    public void delete(@PathVariable String roleId) {
        this.roleService.delete(roleId);
    }

    @GetMapping
    public List<RoleDTO> findAll() {
        return this.roleService.findAll();
    }

}

package org.gestup.backend.controller;

import org.gestup.backend.dto.UserDTO;
import org.gestup.backend.dto.request.AddRoleToUserRequest;
import org.gestup.backend.dto.request.CreateAnyUserRequest;
import org.gestup.backend.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDTO createAny(@RequestBody CreateAnyUserRequest request) {
        return this.userService.createAny(request);
    }

    @GetMapping("/profile")
    public UserDTO find(Authentication authentication) {
        System.out.println(authentication.toString());
        return this.userService.find(authentication);
    }

    @GetMapping
    public List<UserDTO> findAll() {
        return this.userService.findAll();
    }

    @PostMapping("/{userId}/roles")
    public void addRoleToUser(@PathVariable String userId, @RequestBody AddRoleToUserRequest request) {
        this.userService.addRoleToUser(userId, request);
    }

    @DeleteMapping("/{userId}/roles/{roleId}")
    public void removeRoleFromUser(@PathVariable String userId, @PathVariable String roleId) {
        this.userService.removeRoleFromUser(userId, roleId);
    }
}

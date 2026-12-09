package web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import web.Dto.RoleDto;
import web.Dto.UserDto;
import web.Dto.UserRequest;
import web.model.Role;
import web.model.User;
import web.repository.RoleRepository;
import web.service.RoleService;
import web.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/admin/api")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }


    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(UserDto::from)
                .toList();
    }

    @GetMapping("/roles")
    public List<RoleDto> getAllRoles() {
        return roleService.findAll().stream()
                .map(RoleDto::from)
                .toList();
    }


    @GetMapping("/users/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return user != null
                ? ResponseEntity.ok(UserDto.from(user))
                : ResponseEntity.notFound().build();
    }


    @PostMapping("/users")
    public ResponseEntity<UserDto> createUser(@RequestBody UserRequest request) {
        Set<Role> roles = new HashSet<>(roleService.findAllById(request.roleIds()));
        userService.saveUser(request.name(), request.middleName(), request.surName(),
                request.mail(), request.password(), roles);
        User saved = userService.getAllUsers().stream()
                .filter(u -> u.getMail().equals(request.mail()))
                .findFirst()
                .orElseThrow();
        return ResponseEntity.status(HttpStatus.CREATED).body(UserDto.from(saved));
    }


    @PutMapping("/users/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id,
                                              @RequestBody UserRequest request) {
        Set<Role> roles = new HashSet<>(roleService.findAllById(request.roleIds()));
        userService.updateUser(id, request.name(), request.middleName(),
                request.surName(), request.mail(), request.password(), roles);
        User updated = userService.getUserById(id);
        return ResponseEntity.ok(UserDto.from(updated));
    }


    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.removeUserById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public UserDto currentUser(Authentication authentication) {
        User user = userService.findByMail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found: " + authentication.getName()));
        return UserDto.from(user);
    }
}

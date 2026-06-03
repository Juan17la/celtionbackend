package com.peciatech.celtionbackend;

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
    public String crearUsuario(@RequestBody UserReqDTO dto) {
        return userService.crearUsuario(dto);
    }

    @GetMapping
    public List<UserReqDTO> listarUsuarios() {
        return userService.listarUsuarios();
    }

    @GetMapping("/{username}")
    public UserReqDTO obtenerUsuario(@PathVariable String username) {
        return userService.obtenerUsuario(username);
    }

    @DeleteMapping("/{username}")
    public String eliminarUsuario(@PathVariable String username) {
        return userService.eliminarUsuario(username);
    }
}

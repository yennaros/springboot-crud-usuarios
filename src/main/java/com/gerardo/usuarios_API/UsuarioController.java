package com.gerardo.usuarios_API;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario crear(@Valid @RequestBody Usuario usuario){
        return usuarioService.crearUsuario(usuario);
    }

    @GetMapping
    public List<Usuario> listar(){
        return usuarioService.listarUsuario();
    }

    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id){
        return usuarioService.buscarPorId(id);
    }


    @GetMapping("/email/{email}")
    public Usuario buscarPorEmail(@RequestParam String email){
        return usuarioService.buscarPorEmail(email);
    }



    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id){
        usuarioService.borrarUsuario(id);
    }


}

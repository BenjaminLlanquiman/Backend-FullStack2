package com.example.Registro_usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.Registro_usuarios.model.Usuario;
import com.example.Registro_usuarios.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "http://localhost:5173",
    allowedHeaders = "*",
    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE}
)
@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Operaciones de Registro de usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Obtiene todos los usuarios registrados", description = "Optiene una lista de todos los usuarios")
    public ResponseEntity<List<Usuario>> obtenerUsuarios() {
        List<Usuario> usuarios = usuarioService.obtenerUsuarios();

        if(usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(usuarios);
    }

     @GetMapping("/{id}")
     @Operation(summary = "Obtiene todos los usuarios registrados por ID", description = "Busca por ID")
    public ResponseEntity<Usuario> obtenerUnUsuario(@PathVariable Integer id) {
        try {
            Usuario usuario = usuarioService.obtenerUsuario(id);

            return ResponseEntity.ok(usuario);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Crea al usuario", description = "Guarda los datos del usuario")
    public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioService.guardarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualiza por ID", description = "Actuliza solo cuando se busca por id")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
        try {
            Usuario usuarioActualizar = usuarioService.obtenerUsuario(id);

            usuarioActualizar.setId(id);
            usuarioActualizar.setNombre(usuario.getNombre());
            usuarioActualizar.setApellidos(usuario.getApellidos());
            usuarioActualizar.setCorreo(usuario.getCorreo());
            usuarioActualizar.setContrasena(usuario.getContrasena());
            usuarioActualizar.setRegiones(usuario.getRegiones());
            usuarioActualizar.setFechaNacimiento(usuario.getFechaNacimiento());
            usuarioActualizar.setTelefono(usuario.getTelefono());

            usuarioService.guardarUsuario(usuarioActualizar);

            return ResponseEntity.ok(usuario);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina por ID", description = "Elimina a los usuarios por ID")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Integer id) {
        try {
            usuarioService.eliminarUsuario(id);

            return ResponseEntity.noContent().build();
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
}

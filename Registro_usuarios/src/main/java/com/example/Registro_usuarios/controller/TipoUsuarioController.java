package com.example.Registro_usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Registro_usuarios.model.TipoUsuario;
import com.example.Registro_usuarios.service.TipoUsuarioService;

@RestController
@RequestMapping("/api/v1/tipos-usuario")
public class TipoUsuarioController {
      @Autowired
    private TipoUsuarioService tipoUsuarioService;

    @GetMapping
    public ResponseEntity<List<TipoUsuario>> obtenerTiposUsuario() {
        List<TipoUsuario> tiposUsuario = tipoUsuarioService.obtenerTiposUsuario();

        if(tiposUsuario.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(tiposUsuario);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoUsuario> obtenerTipoUsuarioPorId(@PathVariable Integer id) {
        try {
            TipoUsuario tipoUsuario = tipoUsuarioService.obtenerTipoUsuarioPorId(id);
            
            return ResponseEntity.ok(tipoUsuario);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

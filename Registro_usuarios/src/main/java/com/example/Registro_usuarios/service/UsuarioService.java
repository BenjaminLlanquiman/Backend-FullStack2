package com.example.Registro_usuarios.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Registro_usuarios.model.Usuario;
import com.example.Registro_usuarios.repository.UsuarioRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> obtenerUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario obtenerUsuario (Integer id){
        return usuarioRepository.findById(id).get();
    }

    public Usuario guardarUsuario (Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario (Integer id){
        usuarioRepository.deleteById(id);
    }

}

package com.example.Registro_usuarios.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Registro_usuarios.model.Usuario;
import com.example.Registro_usuarios.repository.TipoUsuarioRepository;
import com.example.Registro_usuarios.repository.UsuarioRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TipoUsuarioRepository TipoUsuarioRepository;

    public List<Usuario> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerUsuario(Integer id) {
        return usuarioRepository.findById(id).orElseThrow();
    }

    public Usuario guardarUsuario(Usuario usuario) {

        // 🔐 ENCRIPTAR CONTRASEÑA (solo si no está encriptada)
        if (!usuario.getPassword().startsWith("$2a$")) {
            usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword())
            );
        }

        // 👤 ASIGNAR ROL POR DEFECTO
        if (usuario.getTipoUsuario() == null) {
            usuario.setTipoUsuario(
                com.example.Registro_usuarios.repository.TipoUsuarioRepository.findByNombreTipoIgnoreCase("vendedor")
                    .orElseThrow(() ->
                        new RuntimeException("Rol VENDEDOR no existe")
                    )
            );
        }

        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(Integer id) {
        usuarioRepository.deleteById(id);
    }
}

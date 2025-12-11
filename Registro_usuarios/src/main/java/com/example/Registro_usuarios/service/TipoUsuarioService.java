package com.example.Registro_usuarios.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Registro_usuarios.model.TipoUsuario;
import com.example.Registro_usuarios.repository.TipoUsuarioRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class TipoUsuarioService {
    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    public List<TipoUsuario> obtenerTiposUsuario() {
        return tipoUsuarioRepository.findAll();
    }

    public TipoUsuario obtenerTipoUsuarioPorId(Integer id) {
        return tipoUsuarioRepository.findById(id).get();
    }
}

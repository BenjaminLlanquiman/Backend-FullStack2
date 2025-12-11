package com.example.Registro_usuarios.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.Registro_usuarios.model.TipoUsuario;
import com.example.Registro_usuarios.model.Usuario;
import com.example.Registro_usuarios.repository.TipoUsuarioRepository;
import com.example.Registro_usuarios.repository.UsuarioRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Crear roles si no existen
        TipoUsuario admin = tipoUsuarioRepository.findById(1)
                .orElse(new TipoUsuario(1, "administrador", null));

        TipoUsuario vendedor = tipoUsuarioRepository.findById(2)
                .orElse(new TipoUsuario(2, "vendedor", null));

        tipoUsuarioRepository.save(admin);
        tipoUsuarioRepository.save(vendedor);

        // Crear usuarios solo si no existen
        if (usuarioRepository.findByCorreo("j.doe@duoc.com").isEmpty()) {
            Usuario u1 = new Usuario(
                    null,
                    "12.456.789-1",
                    "John",
                    "Doe",
                    "j.doe@duoc.com",
                    passwordEncoder.encode("*admin1234$"),
                    "Arica",
                    LocalDate.now(),
                    "961690581",
                    admin   // ← AQUI SE ASIGNA EL ROL CORRECTO
            );
            usuarioRepository.save(u1);
        }

        if (usuarioRepository.findByCorreo("j.roe@duoc.com").isEmpty()) {
            Usuario u2 = new Usuario(
                    null,
                    "12.456.782-1",
                    "Rohn",
                    "Roe",
                    "j.roe@duoc.com",
                    passwordEncoder.encode("*Recoder12#"),
                    "Arisa",
                    LocalDate.now(),
                    "961690583",
                    vendedor // ← y este vendedor
            );
            usuarioRepository.save(u2);
        }
    }
}

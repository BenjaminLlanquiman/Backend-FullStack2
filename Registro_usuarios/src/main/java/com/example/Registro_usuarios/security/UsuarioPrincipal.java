package com.example.Registro_usuarios.security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.Registro_usuarios.model.Usuario;

public class UsuarioPrincipal implements UserDetails{

     private Integer id;
    private String correo;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    // Constructor
    public UsuarioPrincipal(Usuario usuario) {
        this.id = usuario.getId();
        this.correo = usuario.getCorreo();
        this.password = usuario.getPassword();

        String nombreTipo;

        if(usuario.getTipoUsuario() != null) {
            nombreTipo = usuario.getTipoUsuario().getNombreTipo();
        } else {
            nombreTipo = "vendedor";
        }

        String rol = switch(nombreTipo.trim().toLowerCase()) {
            case "administrador", "admin"-> "ROLE_ADMIN";
            case "vendedor" -> "ROLE_VENDEDOR";
            default -> "ROLE_USER";
        };

        this.authorities = Collections.singletonList(new SimpleGrantedAuthority(rol));
    }
    // Getter local para obtener el 'id' del usuario principal
    public Integer getId() {
        return id;
    }
    // Sobreescritura de metodos de interfaz UserDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }
    @Override
    public String getPassword() {
        return password;
    }
    @Override
    public String getUsername() {
        return correo;
    }
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
    @Override
    public boolean isEnabled() {
        return true;
    }
    
}

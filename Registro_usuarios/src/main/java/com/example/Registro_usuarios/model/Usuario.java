package com.example.Registro_usuarios.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonProperty("run")
    @Column (nullable = false, unique = true)
    private String run;
    
    @Column (nullable = false)
    private String nombre;

    @Column (nullable = false)
    private String apellidos;

    @Column (nullable  = false)
    private String correo;

   
    @Column (nullable = false)
    private String password;

    @Column (nullable = false)
    private String regiones;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column (nullable = true)
    private LocalDate fechaNacimiento;
   
    @Column (nullable = false)
    private String telefono;

 @ManyToOne
 @JsonBackReference(value = "ref-usuario-tipo-usuario")
 @JoinColumn(name = "id_tipo", foreignKey = @ForeignKey (name = "fk_tipo_usuario"))
 private TipoUsuario tipoUsuario;

}

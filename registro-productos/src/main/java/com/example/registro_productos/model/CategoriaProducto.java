package com.example.registro_productos.model;

import java.util.List;

//import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categoria_producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaProducto{
    @Id
    private Integer id;

    @Column(nullable = false)
    private String categoria;

    //@OneToMany(mappedBy = "categoriaProducto")
    //@JsonManagedReference(value = "ref-producto-categoria")
    //private List<Producto> productos;
}

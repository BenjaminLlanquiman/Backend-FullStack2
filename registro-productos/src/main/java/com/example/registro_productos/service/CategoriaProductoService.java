package com.example.registro_productos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.registro_productos.model.CategoriaProducto;
import com.example.registro_productos.repository.CategoriaProductoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CategoriaProductoService {
    @Autowired
    private CategoriaProductoRepository categoriaProductoRepository;

    // CRUD
    public List<CategoriaProducto> obtenerCategorias() {
        return categoriaProductoRepository.findAll();
    }

    public CategoriaProducto obtenerCategoriaPorId(Integer id) {
        return categoriaProductoRepository.findById(id).get();
    }

    public CategoriaProducto guardarCategoria(CategoriaProducto categoriaProducto) {
        return categoriaProductoRepository.save(categoriaProducto);
    }

    public void eliminarCategoria(Integer id) {
        categoriaProductoRepository.deleteById(id);
    }
}

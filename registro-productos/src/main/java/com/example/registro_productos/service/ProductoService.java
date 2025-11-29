package com.example.registro_productos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.registro_productos.model.Producto;
import com.example.registro_productos.repository.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProductoService {
    @Autowired
    private ProductoRepository productoRepository;

    // Funciones CRUD
    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    public Producto obtenerProductoPorId(Integer id) {
        return productoRepository.findById(id).get();
    }

    public Producto guardarProducto(Producto producto) {
        // Regla de negocio = Stock no puede ser igual o menor al stock critico
        if(producto.getStock() <= producto.getStockCritico()) {
            throw new IllegalArgumentException("Stock ingresado es menor o igual al stock critico");
        }

        return productoRepository.save(producto);
    }

    public void eliminarProducto(Integer id) {
        productoRepository.deleteById(id);
    }
}

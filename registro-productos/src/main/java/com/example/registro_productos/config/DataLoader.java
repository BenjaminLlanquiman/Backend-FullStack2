package com.example.registro_productos.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.registro_productos.model.Producto;
import com.example.registro_productos.repository.ProductoRepository;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Se definen dos productos de inicio
        List<Producto> productos = List.of(
            new Producto(null, "A35", "Matilda", "Dirigida por Danny DeVito y basada en el libro de Roald Dahl, trata sobre una niña genio que desarrolla habilidades psicoquinéticas las cuales usa para tratar con su irresponsable familia y su malvada directora de escuela.", 12000, 20, 150, "comedia", "/api/v1/productos/images/matilda-poster.jpg"),
            new Producto(null, "C03", "Se7en: Los siete pecados capitales", "Dos detectives, protagonizados por Morgan Freeman y Brad Pitt, investigan una serie de asesinatos relacionados con los siete pecados capitales.", 17590, 15, 100, "thriller", "/api/v1/productos/images/seven-poster.jpg")
        );

        // Productos se cargan solo si no hay datos en la tabla 'producto'
        if(productoRepository.count() == 0) {
            productoRepository.saveAll(productos);
        }
    }
}

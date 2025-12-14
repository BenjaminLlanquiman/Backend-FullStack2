package com.example.registro_productos.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.registro_productos.model.Producto;
import com.example.registro_productos.service.ProductoService;

@RestController
@RequestMapping("api/v1/productos")
@Tag(name = "Productos", description = "Operaciones CRUD relacionadas a los productos")
public class ProductoController{
    @Autowired
    private ProductoService productoService;

    @GetMapping
    @Operation(summary = "Retorna todos los productos", description = "Se obtiene una lista con todos los productos")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Se han encontrado todos los productos.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Producto.class)
                )
            ),
            @ApiResponse(responseCode = "204", description = "No hay productos registrados.")
        }
    )
    public ResponseEntity<List<Producto>> obtenerProductos() {
        List<Producto> productos = productoService.obtenerProductos();

        if(productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto.", description = "Se obtiene un producto por su id.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "El producto se encontró exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Producto.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
        }
    )
    public ResponseEntity<Producto> obtenerProductosPorId(@PathVariable Integer id) {
        try {
            Producto producto = productoService.obtenerProductoPorId(id);

            return ResponseEntity.ok(producto);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo producto.", description = "Se crea un nuevo producto.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "El producto se ha creado exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Producto.class)
                )
            ),
            @ApiResponse(responseCode = "400", description = "No se pudo crear el producto.")
        }
    )
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoService.guardarProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto.", description = "Se actualiza un producto a partir de su ID.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "El producto se ha actualizado exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Producto.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
        }
    )
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Integer id, @RequestBody Producto producto) {
        try {
            Producto productoActualizar = productoService.obtenerProductoPorId(id);

            productoActualizar.setId(id);
            productoActualizar.setCodigo(producto.getCodigo());
            productoActualizar.setNombreProducto(producto.getNombreProducto());
            productoActualizar.setDescripcion(producto.getDescripcion());
            productoActualizar.setPrecio(producto.getPrecio());
            productoActualizar.setStockCritico(producto.getStockCritico());
            productoActualizar.setStock(producto.getStock());
            productoActualizar.setCategoria(producto.getCategoria());
            productoActualizar.setImgUrl(producto.getImgUrl());
            //productoActualizar.setCategoriaProducto(producto.getCategoriaProducto());

            productoService.guardarProducto(productoActualizar);

            return ResponseEntity.ok(producto);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto.", description = "Se elimina un producto a partir de su ID.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "204",
                description = "El producto se ha eliminado exitosamente."
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Producto no encontrado."
            )
        }
    )
    public ResponseEntity<?> eliminarProducto(@PathVariable Integer id) {
        try{
            productoService.eliminarProducto(id);
            
            return ResponseEntity.noContent().build();
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoints para la gestion de imagen
    @PostMapping("/{id}/image")
    public ResponseEntity<?> subirImagen(@PathVariable Integer id, @RequestParam("file") MultipartFile file) {
        try {
            String rutaAbsoluta = "src/main/java/com/example/registro_productos/images/";
            String ruta = rutaAbsoluta + file.getOriginalFilename();
            Path path = Paths.get(ruta);

            Files.write(path, file.getBytes());

            // Actualizar producto con ruta de la imagen
            Producto producto = productoService.obtenerProductoPorId(id);
            // Para que la ruta no sea dependiente del path
            producto.setImgUrl("/api/v1/productos/images/" + file.getOriginalFilename());
            productoService.guardarProducto(producto);

            return ResponseEntity.ok("Imagen subida correctamente");
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al subir la imagen");
        }
    }

    @GetMapping("/images/{filename}")
    public ResponseEntity<Resource> obtenerImagen(@PathVariable String filename) {
        try {
            String rutaImagenes = "src/main/java/com/example/registro_productos/images";
            Path path = Paths.get(rutaImagenes).resolve(filename);
            Resource resource = new UrlResource(path.toUri());

            return ResponseEntity.ok().header(HttpHeaders.CONTENT_TYPE, Files.probeContentType(path)).body(resource);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

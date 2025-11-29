package com.example.registro_productos.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.registro_productos.model.CategoriaProducto;
import com.example.registro_productos.service.CategoriaProductoService;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaProductoController {
    @Autowired
    private CategoriaProductoService categoriaProductoService;

    @GetMapping
    @Operation(summary = "Retorna todas las categorias", description = "Se obtiene una lista con todas las categorias")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Se han encontrado todas las categorias.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CategoriaProducto.class)
                )
            ),
            @ApiResponse(responseCode = "204", description = "No hay categorias registradas.")
        }
    )
    public ResponseEntity<List<CategoriaProducto>> obtenerCategorias() {
        List<CategoriaProducto> categorias = categoriaProductoService.obtenerCategorias();

        if(categorias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una categorias.", description = "Se obtiene una categorias por su id.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "La categoria se encontró exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CategoriaProducto.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Categoria no encontrada.")
        }
    )
    public ResponseEntity<CategoriaProducto> obtenerCategoriaPorId(@PathVariable Integer id) {
        try{
            CategoriaProducto categoriaProducto = categoriaProductoService.obtenerCategoriaPorId(id);

            return ResponseEntity.ok(categoriaProducto);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Crear una nueva categoria.", description = "Se crea una nueva categoria.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "201",
                description = "La categoria se ha creado exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CategoriaProducto.class)
                )
            ),
            @ApiResponse(responseCode = "400", description = "No se pudo crear la categoria.")
        }
    )
    public ResponseEntity<CategoriaProducto> crearCategoria(@RequestBody CategoriaProducto categoriaProducto) {
        CategoriaProducto nuevaCategoria = categoriaProductoService.guardarCategoria(categoriaProducto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCategoria);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una categoria.", description = "Se actualiza una categoria a partir de su ID.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "La categoria se ha actualizado exitosamente.",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = CategoriaProducto.class)
                )
            ),
            @ApiResponse(responseCode = "404", description = "Categoria no encontrada.")
        }
    )
    public ResponseEntity<CategoriaProducto> actualizarCategoria(@PathVariable Integer id, @RequestBody CategoriaProducto categoriaProducto) {
        try {
            CategoriaProducto actualizarCategoria = categoriaProductoService.obtenerCategoriaPorId(id);

            actualizarCategoria.setId(id);
            actualizarCategoria.setCategoria(categoriaProducto.getCategoria());

            categoriaProductoService.guardarCategoria(actualizarCategoria);
            
            return ResponseEntity.ok(categoriaProducto);
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoria.", description = "Se elimina una categoria a partir de su ID.")
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "204",
                description = "La categoria se ha eliminado exitosamente."
            ),
            @ApiResponse(
                responseCode = "404",
                description = "Categoria no encontrado."
            )
        }
    )
    public ResponseEntity<?> eliminarCategoria(@PathVariable Integer id) {
        try {
            categoriaProductoService.eliminarCategoria(id);

            return ResponseEntity.noContent().build();
        } catch(Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}

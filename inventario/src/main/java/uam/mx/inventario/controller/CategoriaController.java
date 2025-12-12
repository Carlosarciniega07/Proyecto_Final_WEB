package uam.mx.inventario.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.mx.inventario.entity.Categoria;
import uam.mx.inventario.service.CategoriaService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias") // La URL base será: http://localhost:8080/api/categorias
@CrossOrigin(origins = "http://localhost:4200")
public class CategoriaController {
@Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public List<Categoria> listarTodas() {
        return categoriaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable Integer id) {
        Optional<Categoria> categoria = categoriaService.obtenerPorId(id);
        
        if (categoria.isPresent()) {
            return ResponseEntity.ok(categoria.get()); // Retorna 200 OK y el objeto
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 Not Found
        }
    }

    @PostMapping
    public ResponseEntity<Categoria> guardar(@RequestBody Categoria categoria) {
        Categoria nuevaCategoria = categoriaService.guardar(categoria);
        return ResponseEntity.ok(nuevaCategoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build(); // Retorna 204 No Content (éxito sin cuerpo)
    }
}

package uam.mx.inventario.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.mx.inventario.entity.MovimientoStock;
import uam.mx.inventario.service.MovimientoStockService;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "http://localhost:4200")
public class MovimientoStockController {
    @Autowired
    private MovimientoStockService movimientoService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody MovimientoStock movimiento) {
        try {
            MovimientoStock nuevo = movimientoService.registrarMovimiento(movimiento);
            return ResponseEntity.ok(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/producto/{id}")
    public List<MovimientoStock> listarPorProducto(@PathVariable Integer id) {
        return movimientoService.obtenerPorProducto(id);
    }
}

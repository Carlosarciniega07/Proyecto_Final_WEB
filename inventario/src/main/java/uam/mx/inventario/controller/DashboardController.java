package uam.mx.inventario.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import uam.mx.inventario.entity.Producto;
import uam.mx.inventario.repository.CategoriaRepository;
import uam.mx.inventario.repository.ProductoRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {
    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/metricas")
    public Map<String, Object> obtenerMetricas() {
        Map<String, Object> metricas = new HashMap<>();

        long totalCategorias = categoriaRepository.count();
        long totalProductos = productoRepository.count();

        List<Producto> productosBajoStock = productoRepository.findByStockActualLessThan(10);

        metricas.put("totalCategorias", totalCategorias);
        metricas.put("totalProductos", totalProductos);
        metricas.put("productosBajoStock", productosBajoStock);

        return metricas;
    }
}
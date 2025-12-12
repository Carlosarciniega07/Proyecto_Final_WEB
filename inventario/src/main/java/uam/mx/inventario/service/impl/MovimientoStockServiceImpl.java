package uam.mx.inventario.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uam.mx.inventario.entity.MovimientoStock;
import uam.mx.inventario.entity.Producto;
import uam.mx.inventario.repository.MovimientoStockRepository;
import uam.mx.inventario.repository.ProductoRepository;
import uam.mx.inventario.service.MovimientoStockService;

import java.util.List;

@Service
public class MovimientoStockServiceImpl implements MovimientoStockService {
    @Autowired
    private MovimientoStockRepository movimientoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    @Transactional
    public MovimientoStock registrarMovimiento(MovimientoStock movimiento) {
        
        Producto producto = productoRepository.findById(movimiento.getProducto().getId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        String tipo = movimiento.getTipo().toUpperCase();
        int stockActual = producto.getStockActual();
        int cantidad = movimiento.getCantidad();

        if ("ENTRADA".equals(tipo)) {
            producto.setStockActual(stockActual + cantidad);
        } else if ("SALIDA".equals(tipo)) {
            if (stockActual < cantidad) {
                throw new RuntimeException("Stock insuficiente para realizar la salida");
            }
            producto.setStockActual(stockActual - cantidad);
        } else {
            throw new RuntimeException("Tipo de movimiento inválido (Use ENTRADA o SALIDA)");
        }

        productoRepository.save(producto);

        movimiento.setFecha(java.time.LocalDateTime.now());
        return movimientoRepository.save(movimiento);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoStock> obtenerPorProducto(Integer productoId) {
        return movimientoRepository.findByProductoId(productoId);
    }
}

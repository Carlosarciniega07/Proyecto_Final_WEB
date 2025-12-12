package uam.mx.inventario.service;
import java.util.List;
import uam.mx.inventario.entity.MovimientoStock;

public interface MovimientoStockService {
    MovimientoStock registrarMovimiento(MovimientoStock movimiento);
    List<MovimientoStock> obtenerPorProducto(Integer productoId);
}

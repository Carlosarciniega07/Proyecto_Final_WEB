package uam.mx.inventario.service;
import java.util.List;
import java.util.Optional;
import uam.mx.inventario.entity.Producto;

public interface ProductoService {
    List<Producto> obtenerTodos();
    Optional<Producto> obtenerPorId(Integer id);
    Producto guardar(Producto producto);
    void eliminar(Integer id);

    List<Producto> obtenerPorCategoria(Integer categoriaId);
}


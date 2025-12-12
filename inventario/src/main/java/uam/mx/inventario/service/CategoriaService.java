package uam.mx.inventario.service;
import java.util.List;
import java.util.Optional;
import uam.mx.inventario.entity.Categoria;

public interface CategoriaService {
List<Categoria> obtenerTodas();
    Optional<Categoria> obtenerPorId(Integer id);
    Categoria guardar(Categoria categoria);
    void eliminar(Integer id);
}

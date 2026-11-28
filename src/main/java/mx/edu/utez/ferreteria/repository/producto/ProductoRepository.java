package mx.edu.utez.ferreteria.repository.producto;

import mx.edu.utez.ferreteria.model.producto.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsByCodigoInterno(String codigoInterno);
    List<Producto> findByActivoTrue();
    List<Producto> findByProveedorId(Long proveedorId);
}
package mx.edu.utez.ferreteria.repository.proveedor;

import mx.edu.utez.ferreteria.model.proveedor.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}
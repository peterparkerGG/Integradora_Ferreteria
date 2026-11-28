package mx.edu.utez.ferreteria.repository.venta;

import mx.edu.utez.ferreteria.model.venta.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
}
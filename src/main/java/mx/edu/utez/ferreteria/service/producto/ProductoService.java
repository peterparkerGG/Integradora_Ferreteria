package mx.edu.utez.ferreteria.service.producto;

import jakarta.transaction.Transactional;
import mx.edu.utez.ferreteria.controller.producto.dto.RequestProductoDTO;
import mx.edu.utez.ferreteria.exception.CustomException;
import mx.edu.utez.ferreteria.model.producto.ModalidadVenta;
import mx.edu.utez.ferreteria.model.producto.Producto;
import mx.edu.utez.ferreteria.model.proveedor.Proveedor;
import mx.edu.utez.ferreteria.repository.producto.ProductoRepository;
import mx.edu.utez.ferreteria.repository.proveedor.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProveedorRepository proveedorRepository;

    public ProductoService(ProductoRepository productoRepository,
                           ProveedorRepository proveedorRepository) {
        this.productoRepository = productoRepository;
        this.proveedorRepository = proveedorRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByActivoTrue();
    }

    public List<Producto> listarPorProveedor(Long proveedorId) {
        return productoRepository.findByProveedorId(proveedorId);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new CustomException("El producto con ID " + id + " no existe"));
    }

    @Transactional
    public Producto registrar(RequestProductoDTO dto) {
        if (productoRepository.existsByCodigoInterno(dto.getCodigoInterno())) {
            throw new CustomException("Ya existe un producto con el código interno '" + dto.getCodigoInterno() + "'");
        }

        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(() -> new CustomException("El proveedor con ID " + dto.getProveedorId() + " no existe"));

        String unidad = validarUnidadMedida(dto.getModalidadVenta(), dto.getUnidadMedida());
        Double ventaMinima = (dto.getVentaMinima() != null) ? dto.getVentaMinima() : 1.0;

        Producto producto = new Producto();
        producto.setCodigoInterno(dto.getCodigoInterno());
        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setProveedor(proveedor);
        producto.setModalidadVenta(dto.getModalidadVenta());
        producto.setUnidadMedida(unidad);
        producto.setPrecioProveedor(dto.getPrecioProveedor());
        producto.setPrecioVenta(dto.getPrecioVenta());
        producto.setVentaMinima(ventaMinima);
        producto.setExistencia(dto.getExistencia());
        producto.setUbicacion(dto.getUbicacion());
        producto.setActivo(true);

        return productoRepository.save(producto);
    }

    @Transactional
    public Producto actualizar(Long id, RequestProductoDTO dto) {
        Producto producto = obtenerPorId(id);

        if (!producto.getCodigoInterno().equals(dto.getCodigoInterno()) &&
                productoRepository.existsByCodigoInterno(dto.getCodigoInterno())) {
            throw new CustomException("Ya existe un producto con el código interno '" + dto.getCodigoInterno() + "'");
        }

        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(() -> new CustomException("El proveedor con ID " + dto.getProveedorId() + " no existe"));

        String unidad = validarUnidadMedida(dto.getModalidadVenta(), dto.getUnidadMedida());
        Double ventaMinima = (dto.getVentaMinima() != null) ? dto.getVentaMinima() : 1.0;

        producto.setCodigoInterno(dto.getCodigoInterno());
        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setProveedor(proveedor);
        producto.setModalidadVenta(dto.getModalidadVenta());
        producto.setUnidadMedida(unidad);
        producto.setPrecioProveedor(dto.getPrecioProveedor());
        producto.setPrecioVenta(dto.getPrecioVenta());
        producto.setVentaMinima(ventaMinima);
        producto.setExistencia(dto.getExistencia());
        producto.setUbicacion(dto.getUbicacion());

        return productoRepository.save(producto);
    }

    @Transactional
    public Producto cambiarEstado(Long id) {
        Producto producto = obtenerPorId(id);
        producto.setActivo(!producto.isActivo());
        return productoRepository.save(producto);
    }

    private String validarUnidadMedida(ModalidadVenta modalidad, String unidad) {
        if (modalidad == ModalidadVenta.POR_UNIDAD_MEDIDA) {
            if (unidad == null || unidad.isBlank()) {
                throw new CustomException("La unidad de medida es obligatoria cuando la modalidad es POR_UNIDAD_MEDIDA (ej. metro, kg, litro)");
            }
            return unidad.trim();
        }
        return (unidad == null || unidad.isBlank()) ? "pieza" : unidad.trim();
    }
}
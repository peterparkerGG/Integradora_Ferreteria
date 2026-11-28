package mx.edu.utez.ferreteria.service.venta;

import jakarta.transaction.Transactional;
import mx.edu.utez.ferreteria.controller.venta.dto.DetalleVentaItemDTO;
import mx.edu.utez.ferreteria.controller.venta.dto.RequestRegistrarVentaDTO;
import mx.edu.utez.ferreteria.exception.CustomException;
import mx.edu.utez.ferreteria.model.producto.Producto;
import mx.edu.utez.ferreteria.model.usuario.RolUsuario;
import mx.edu.utez.ferreteria.model.usuario.Usuario;
import mx.edu.utez.ferreteria.model.venta.DetalleVenta;
import mx.edu.utez.ferreteria.model.venta.Venta;
import mx.edu.utez.ferreteria.repository.producto.ProductoRepository;
import mx.edu.utez.ferreteria.repository.usuario.UsuarioRepository;
import mx.edu.utez.ferreteria.repository.venta.VentaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public VentaService(VentaRepository ventaRepository,
                        ProductoRepository productoRepository,
                        UsuarioRepository usuarioRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    public Venta obtenerPorId(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new CustomException("La venta con ID " + id + " no existe"));
    }

    @Transactional
    public Venta registrarVenta(RequestRegistrarVentaDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new CustomException("El usuario con ID " + dto.getUsuarioId() + " no existe"));

        if (!usuario.isActivo()) {
            throw new CustomException("El usuario está desactivado y no puede registrar ventas");
        }

        if (usuario.getRol() != RolUsuario.MOSTRADOR && usuario.getRol() != RolUsuario.ADMINISTRADOR) {
            throw new CustomException("El rol " + usuario.getRol() + " no tiene permisos para registrar ventas");
        }

        Venta venta = new Venta();
        venta.setUsuario(usuario);
        venta.setFecha(LocalDateTime.now());

        double totalVenta = 0.0;

        for (DetalleVentaItemDTO item : dto.getItems()) {
            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new CustomException("El producto con ID " + item.getProductoId() + " no existe"));

            if (!producto.isActivo()) {
                throw new CustomException("El producto '" + producto.getNombre() + "' está inactivo y no puede venderse");
            }

            if (item.getCantidad() < producto.getVentaMinima()) {
                throw new CustomException("La cantidad solicitada para '" + producto.getNombre() +
                        "' (" + item.getCantidad() + " " + producto.getUnidadMedida() +
                        ") es menor a la venta mínima permitida (" + producto.getVentaMinima() + " " + producto.getUnidadMedida() + ")");
            }

            if (item.getCantidad() > producto.getExistencia()) {
                throw new CustomException("Existencia insuficiente para '" + producto.getNombre() +
                        "'. Disponible: " + producto.getExistencia() + " " + producto.getUnidadMedida() +
                        ", solicitado: " + item.getCantidad() + " " + producto.getUnidadMedida());
            }

            producto.setExistencia(producto.getExistencia() - item.getCantidad());
            productoRepository.save(producto);

            double precioAlMomento = producto.getPrecioVenta();
            double subtotal = item.getCantidad() * precioAlMomento;
            totalVenta += subtotal;

            DetalleVenta detalle = new DetalleVenta();
            detalle.setVenta(venta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(precioAlMomento);
            detalle.setSubtotal(subtotal);

            venta.getDetalles().add(detalle);
        }

        venta.setTotal(totalVenta);
        return ventaRepository.save(venta);
    }
}
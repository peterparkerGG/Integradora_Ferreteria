package mx.edu.utez.ferreteria.service.compra;

import jakarta.transaction.Transactional;
import mx.edu.utez.ferreteria.controller.compra.dto.DetalleCompraItemDTO;
import mx.edu.utez.ferreteria.controller.compra.dto.RequestRegistrarCompraDTO;
import mx.edu.utez.ferreteria.exception.CustomException;
import mx.edu.utez.ferreteria.model.compra.Compra;
import mx.edu.utez.ferreteria.model.compra.DetalleCompra;
import mx.edu.utez.ferreteria.model.producto.Producto;
import mx.edu.utez.ferreteria.model.proveedor.Proveedor;
import mx.edu.utez.ferreteria.model.usuario.RolUsuario;
import mx.edu.utez.ferreteria.model.usuario.Usuario;
import mx.edu.utez.ferreteria.repository.compra.CompraRepository;
import mx.edu.utez.ferreteria.repository.producto.ProductoRepository;
import mx.edu.utez.ferreteria.repository.proveedor.ProveedorRepository;
import mx.edu.utez.ferreteria.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompraService {

    private final CompraRepository compraRepository;
    private final ProveedorRepository proveedorRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public CompraService(CompraRepository compraRepository,
                         ProveedorRepository proveedorRepository,
                         ProductoRepository productoRepository,
                         UsuarioRepository usuarioRepository) {
        this.compraRepository = compraRepository;
        this.proveedorRepository = proveedorRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Compra> listarTodas() {
        return compraRepository.findAll();
    }

    public Compra obtenerPorId(Long id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new CustomException("La compra con ID " + id + " no existe"));
    }

    @Transactional
    public Compra registrarCompra(RequestRegistrarCompraDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new CustomException("El usuario con ID " + dto.getUsuarioId() + " no existe"));

        if (!usuario.isActivo()) {
            throw new CustomException("El usuario está desactivado y no puede registrar operaciones");
        }

        if (usuario.getRol() != RolUsuario.ALMACEN && usuario.getRol() != RolUsuario.ADMINISTRADOR) {
            throw new CustomException("El rol " + usuario.getRol() + " no tiene permisos para registrar compras");
        }

        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(() -> new CustomException("El proveedor con ID " + dto.getProveedorId() + " no existe"));

        Compra compra = new Compra();
        compra.setProveedor(proveedor);
        compra.setUsuario(usuario);
        compra.setFecha(LocalDateTime.now());

        double totalCompra = 0.0;

        for (DetalleCompraItemDTO item : dto.getItems()) {
            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new CustomException("El producto con ID " + item.getProductoId() + " no existe"));

            if (!producto.getProveedor().getId().equals(proveedor.getId())) {
                throw new CustomException("El producto '" + producto.getNombre() +
                        "' pertenece al proveedor '" + producto.getProveedor().getNombre() +
                        "', no a '" + proveedor.getNombre() + "'");
            }

            producto.setExistencia(producto.getExistencia() + item.getCantidad());

            if (item.isActualizarPrecioProveedor()) {
                producto.setPrecioProveedor(item.getCostoUnitario());
            }

            productoRepository.save(producto);

            double subtotal = item.getCantidad() * item.getCostoUnitario();
            totalCompra += subtotal;

            DetalleCompra detalle = new DetalleCompra();
            detalle.setCompra(compra);
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setCostoUnitario(item.getCostoUnitario());
            detalle.setSubtotal(subtotal);

            compra.getDetalles().add(detalle);
        }

        compra.setTotal(totalCompra);
        return compraRepository.save(compra);
    }
}
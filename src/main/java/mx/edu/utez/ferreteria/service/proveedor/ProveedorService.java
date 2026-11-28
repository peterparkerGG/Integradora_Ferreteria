package mx.edu.utez.ferreteria.service.proveedor;

import jakarta.transaction.Transactional;
import mx.edu.utez.ferreteria.controller.proveedor.dto.RequestProveedorDTO;
import mx.edu.utez.ferreteria.exception.CustomException;
import mx.edu.utez.ferreteria.model.proveedor.Proveedor;
import mx.edu.utez.ferreteria.repository.proveedor.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }

    public Proveedor obtenerPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new CustomException("El proveedor con ID " + id + " no existe"));
    }

    @Transactional
    public Proveedor registrar(RequestProveedorDTO dto) {
        Proveedor proveedor = new Proveedor();
        proveedor.setNombre(dto.getNombre());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setCorreo(dto.getCorreo());
        proveedor.setContacto(dto.getContacto());
        proveedor.setNotasOperativas(dto.getNotasOperativas());
        return proveedorRepository.save(proveedor);
    }

    @Transactional
    public Proveedor actualizar(Long id, RequestProveedorDTO dto) {
        Proveedor proveedor = obtenerPorId(id);
        proveedor.setNombre(dto.getNombre());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setCorreo(dto.getCorreo());
        proveedor.setContacto(dto.getContacto());
        proveedor.setNotasOperativas(dto.getNotasOperativas());
        return proveedorRepository.save(proveedor);
    }
}
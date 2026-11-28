package mx.edu.utez.ferreteria.controller.proveedor;

import jakarta.validation.Valid;
import mx.edu.utez.ferreteria.controller.proveedor.dto.RequestProveedorDTO;
import mx.edu.utez.ferreteria.model.proveedor.Proveedor;
import mx.edu.utez.ferreteria.service.proveedor.ProveedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proveedor")
@CrossOrigin({"*"})
public class ProveedorController {

    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public ResponseEntity<List<Proveedor>> listarTodos() {
        return ResponseEntity.ok(proveedorService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Proveedor> registrar(@RequestBody @Valid RequestProveedorDTO dto) {
        return ResponseEntity.status(201).body(proveedorService.registrar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proveedor> actualizar(@PathVariable Long id, @RequestBody @Valid RequestProveedorDTO dto) {
        return ResponseEntity.ok(proveedorService.actualizar(id, dto));
    }
}
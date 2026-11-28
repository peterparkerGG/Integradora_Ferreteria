package mx.edu.utez.ferreteria.controller.venta;

import jakarta.validation.Valid;
import mx.edu.utez.ferreteria.controller.venta.dto.RequestRegistrarVentaDTO;
import mx.edu.utez.ferreteria.model.venta.Venta;
import mx.edu.utez.ferreteria.service.venta.VentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venta")
@CrossOrigin({"*"})
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public ResponseEntity<List<Venta>> listarTodas() {
        return ResponseEntity.ok(ventaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.obtenerPorId(id));
    }

    @PostMapping("/registrar")
    public ResponseEntity<Venta> registrarVenta(@RequestBody @Valid RequestRegistrarVentaDTO dto) {
        return ResponseEntity.status(201).body(ventaService.registrarVenta(dto));
    }
}
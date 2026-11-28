package mx.edu.utez.ferreteria.controller.compra;

import jakarta.validation.Valid;
import mx.edu.utez.ferreteria.controller.compra.dto.RequestRegistrarCompraDTO;
import mx.edu.utez.ferreteria.model.compra.Compra;
import mx.edu.utez.ferreteria.service.compra.CompraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compra")
@CrossOrigin({"*"})
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping
    public ResponseEntity<List<Compra>> listarTodas() {
        return ResponseEntity.ok(compraService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compra> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(compraService.obtenerPorId(id));
    }

    @PostMapping("/registrar")
    public ResponseEntity<Compra> registrarCompra(@RequestBody @Valid RequestRegistrarCompraDTO dto) {
        return ResponseEntity.status(201).body(compraService.registrarCompra(dto));
    }
}
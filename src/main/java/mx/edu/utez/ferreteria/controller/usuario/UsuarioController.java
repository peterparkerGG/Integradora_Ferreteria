package mx.edu.utez.ferreteria.controller.usuario;

import jakarta.validation.Valid;
import mx.edu.utez.ferreteria.controller.usuario.dto.RequestLoginDTO;
import mx.edu.utez.ferreteria.controller.usuario.dto.RequestUsuarioDTO;
import mx.edu.utez.ferreteria.model.usuario.Usuario;
import mx.edu.utez.ferreteria.service.usuario.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
@CrossOrigin({"*"})
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Usuario> registrar(@RequestBody @Valid RequestUsuarioDTO dto) {
        return ResponseEntity.status(201).body(usuarioService.registrar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody @Valid RequestUsuarioDTO dto) {
        return ResponseEntity.ok(usuarioService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Usuario> cambiarEstado(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.cambiarEstado(id));
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody @Valid RequestLoginDTO dto) {
        return ResponseEntity.ok(usuarioService.login(dto));
    }
}
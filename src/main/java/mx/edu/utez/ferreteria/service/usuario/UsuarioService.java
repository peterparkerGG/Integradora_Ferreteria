package mx.edu.utez.ferreteria.service.usuario;

import jakarta.transaction.Transactional;
import mx.edu.utez.ferreteria.controller.usuario.dto.RequestLoginDTO;
import mx.edu.utez.ferreteria.controller.usuario.dto.RequestUsuarioDTO;
import mx.edu.utez.ferreteria.exception.CustomException;
import mx.edu.utez.ferreteria.model.usuario.Usuario;
import mx.edu.utez.ferreteria.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new CustomException("El usuario con ID " + id + " no existe"));
    }

    @Transactional
    public Usuario registrar(RequestUsuarioDTO dto) {
        if (usuarioRepository.existsByUsername(dto.getUsername())) {
            throw new CustomException("El nombre de usuario '" + dto.getUsername() + "' ya está en uso");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(dto.getPassword());
        usuario.setRol(dto.getRol());
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public Usuario actualizar(Long id, RequestUsuarioDTO dto) {
        Usuario usuario = obtenerPorId(id);

        if (!usuario.getUsername().equals(dto.getUsername()) &&
                usuarioRepository.existsByUsername(dto.getUsername())) {
            throw new CustomException("El nombre de usuario '" + dto.getUsername() + "' ya está en uso");
        }

        usuario.setNombre(dto.getNombre());
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(dto.getPassword());
        usuario.setRol(dto.getRol());
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public Usuario cambiarEstado(Long id) {
        Usuario usuario = obtenerPorId(id);
        usuario.setActivo(!usuario.isActivo());
        return usuarioRepository.save(usuario);
    }

    public Usuario login(RequestLoginDTO dto) {
        Usuario usuario = usuarioRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new CustomException("Usuario o contraseña incorrectos"));

        if (!usuario.getPassword().equals(dto.getPassword())) {
            throw new CustomException("Usuario o contraseña incorrectos");
        }

        if (!usuario.isActivo()) {
            throw new CustomException("El usuario se encuentra desactivado y no puede ingresar");
        }

        return usuario;
    }
}
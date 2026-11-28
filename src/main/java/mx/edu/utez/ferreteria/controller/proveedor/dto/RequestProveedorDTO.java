package mx.edu.utez.ferreteria.controller.proveedor.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestProveedorDTO {

    @NotBlank(message = "El nombre del proveedor es obligatorio")
    private String nombre;

    private String telefono;
    private String correo;
    private String contacto;
    private String notasOperativas;
}
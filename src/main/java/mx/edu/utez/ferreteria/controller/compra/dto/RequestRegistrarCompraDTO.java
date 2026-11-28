package mx.edu.utez.ferreteria.controller.compra.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestRegistrarCompraDTO {

    @NotNull(message = "El ID del usuario que registra la compra es obligatorio")
    private Long usuarioId;

    @NotNull(message = "El ID del proveedor es obligatorio")
    private Long proveedorId;

    @NotEmpty(message = "La compra debe incluir al menos un producto")
    @Valid
    private List<DetalleCompraItemDTO> items;
}
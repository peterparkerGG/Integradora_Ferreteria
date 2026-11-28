package mx.edu.utez.ferreteria.controller.venta.dto;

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
public class RequestRegistrarVentaDTO {

    @NotNull(message = "El ID del cajero/usuario es obligatorio")
    private Long usuarioId;

    @NotEmpty(message = "La venta debe incluir al menos un producto")
    @Valid
    private List<DetalleVentaItemDTO> items;
}
package mx.edu.utez.ferreteria.controller.producto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.ferreteria.model.producto.ModalidadVenta;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestProductoDTO {

    @NotBlank(message = "El código interno es obligatorio")
    private String codigoInterno;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    @NotNull(message = "El proveedor es obligatorio")
    private Long proveedorId;

    @NotNull(message = "La modalidad de venta es obligatoria")
    private ModalidadVenta modalidadVenta;

    private String unidadMedida;

    @NotNull(message = "El precio de proveedor es obligatorio")
    @Positive(message = "El precio de proveedor debe ser mayor a 0")
    private Double precioProveedor;

    @NotNull(message = "El precio de venta es obligatorio")
    @Positive(message = "El precio de venta debe ser mayor a 0")
    private Double precioVenta;

    @Positive(message = "La venta mínima debe ser mayor a 0")
    private Double ventaMinima;

    @NotNull(message = "La existencia inicial es obligatoria")
    @PositiveOrZero(message = "La existencia no puede ser negativa")
    private Double existencia;

    private String ubicacion;
}
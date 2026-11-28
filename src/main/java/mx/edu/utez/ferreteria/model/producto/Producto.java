package mx.edu.utez.ferreteria.model.producto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.ferreteria.model.proveedor.Proveedor;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigoInterno;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String categoria;

    @ManyToOne
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ModalidadVenta modalidadVenta;

    @Column(nullable = false)
    private String unidadMedida;

    @Column(nullable = false)
    private Double precioProveedor;

    @Column(nullable = false)
    private Double precioVenta;

    @Column(nullable = false)
    private Double ventaMinima;

    @Column(nullable = false)
    private Double existencia;

    private String ubicacion;

    private boolean activo = true;
}
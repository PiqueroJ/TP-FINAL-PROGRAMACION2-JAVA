package com.Piquero.trabajofinalprog2.modelos;

import com.Piquero.trabajofinalprog2.utilidades.CategoriaHerramienta;
import com.Piquero.trabajofinalprog2.utilidades.EstadoHerramientas;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "herramienta")
@Getter
@Setter
@NoArgsConstructor
public class Herramienta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", length = 11, nullable = false)
    private Integer id;
    
    @NotBlank
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    
    @NotBlank
    @Column(name = "descripcion", length = 150, nullable = false)
    private String descripcion;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", length = 30, nullable = false)
    private CategoriaHerramienta categoria;
    
    @NotBlank
    @Column(name = "marca", length = 100, nullable = false)
    private String marca;
    
    @NotBlank
    @Column(name = "modelo", length = 100, nullable = false)
    private String modelo;
    
    @NotNull
    @DecimalMin(value = "0.0" , inclusive = false)
    @Column(name = "Precia_Por_Dia", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioDia;
    
    @NotNull
    @Min(0)
    @Column(name = "cantidad_Total", nullable = false)
    private Integer cantidadTotal;
    
    @Min(0)
    @Column(name = "cantidad_Disponible", nullable = false)
    private Integer cantidadDisponible;
    
    @Min(0)
    @Column(name = "cantidad_Prestada", nullable = false)
    private Integer cantidadPrestada;
    
    @Min(0)
    @Column(name = "cantidad_prestamos", nullable = false)
    private Integer cantidadPrestamos;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", length = 100, nullable = false)
    private EstadoHerramientas estado;
    
}

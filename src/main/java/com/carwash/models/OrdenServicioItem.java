package com.carwash.models;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "orden_servicio_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenServicioItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int cantidad;
    private BigDecimal precioAplicado;
    private String notas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servicio_id")
    private Servicio servicio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_servicio_id")
    private OrdenServicio ordenServicio;

    public BigDecimal getSubtotal() {
        return precioAplicado.multiply(BigDecimal.valueOf(cantidad));
    }
}

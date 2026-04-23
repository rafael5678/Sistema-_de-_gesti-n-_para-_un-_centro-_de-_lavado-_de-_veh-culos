package com.carwash.models;

import com.carwash.models.enums.EstadoOrden;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordenes_servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaFinalizacion;

    @Enumerated(EnumType.STRING)
    private EstadoOrden estado;

    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehiculo_id")
    private Vehiculo vehiculo;

    @OneToMany(mappedBy = "ordenServicio", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrdenServicioItem> items = new ArrayList<>();

    public BigDecimal calcularTotal() {
        return items.stream()
                .map(item -> item.getPrecioAplicado().multiply(BigDecimal.valueOf(item.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (estado == null) estado = EstadoOrden.REGISTRADA;
        if (numero == null) numero = "ORD-" + System.currentTimeMillis();
    }
}

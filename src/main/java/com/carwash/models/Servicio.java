package com.carwash.models;

import com.carwash.models.strategy.PrecioStrategy;
import com.carwash.models.strategy.PrecioStrategyConverter;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "servicios")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private boolean activo = true;

    @Convert(converter = PrecioStrategyConverter.class)
    @Column(columnDefinition = "TEXT")
    private PrecioStrategy estrategiaPrecio;

    public BigDecimal calcularPrecio(Vehiculo vehiculo) {
        return estrategiaPrecio.calcularPrecio(vehiculo);
    }
}

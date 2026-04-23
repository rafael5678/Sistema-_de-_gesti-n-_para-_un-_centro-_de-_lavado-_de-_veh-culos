package com.carwash.models.strategy;

import com.carwash.models.Vehiculo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrecioPorTipoVehiculo implements PrecioStrategy {
    private BigDecimal precioBase;

    @Override
    public BigDecimal calcularPrecio(Vehiculo vehiculo) {
        double factor = vehiculo.getTipo().getFactor();
        return precioBase.multiply(BigDecimal.valueOf(factor));
    }

    @Override
    public String getDescripcion() {
        return "Precio Base: $" + precioBase + " (ajustado por tipo de vehículo)";
    }
}

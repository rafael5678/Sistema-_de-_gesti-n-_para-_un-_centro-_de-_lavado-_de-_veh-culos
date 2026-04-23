package com.carwash.models.strategy;

import com.carwash.models.Vehiculo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrecioFijo implements PrecioStrategy {
    private BigDecimal monto;

    @Override
    public BigDecimal calcularPrecio(Vehiculo vehiculo) {
        return monto;
    }

    @Override
    public String getDescripcion() {
        return "Precio Fijo: $" + monto;
    }
}

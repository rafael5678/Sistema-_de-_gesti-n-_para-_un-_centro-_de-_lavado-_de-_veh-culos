package com.carwash.models.strategy;

import com.carwash.models.Vehiculo;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.math.BigDecimal;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PrecioFijo.class, name = "fijo"),
    @JsonSubTypes.Type(value = PrecioPorTipoVehiculo.class, name = "por_tipo")
})
public interface PrecioStrategy {
    BigDecimal calcularPrecio(Vehiculo vehiculo);
    String getDescripcion();
}

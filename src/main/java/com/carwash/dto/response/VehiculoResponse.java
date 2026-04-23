package com.carwash.dto.response;

import com.carwash.models.enums.TipoVehiculo;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehiculoResponse {
    private Long id;
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private TipoVehiculo tipo;
    private Long clienteId;
}

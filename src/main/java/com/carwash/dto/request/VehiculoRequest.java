package com.carwash.dto.request;

import com.carwash.models.enums.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehiculoRequest {
    @NotBlank(message = "La placa es obligatoria")
    private String placa;
    
    @NotBlank(message = "La marca es obligatoria")
    private String marca;
    
    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;
    
    private int anio;
    private String color;
    
    @NotNull(message = "El tipo de vehículo es obligatorio")
    private TipoVehiculo tipo;
}

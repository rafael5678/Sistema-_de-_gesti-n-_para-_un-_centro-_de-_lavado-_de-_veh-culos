package com.carwash.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class OrdenServicioRequest {
    @NotNull(message = "El vehículo es obligatorio")
    private Long vehiculoId;
    
    private String observaciones;
    
    @NotEmpty(message = "La orden debe tener al menos un item")
    private List<OrdenItemRequest> items;

    @Data
    public static class OrdenItemRequest {
        @NotNull(message = "El servicio es obligatorio")
        private Long servicioId;
        private int cantidad = 1;
        private String notas;
    }
}

package com.carwash.dto.response;

import com.carwash.models.enums.EstadoOrden;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrdenServicioResponse {
    private Long id;
    private String numero;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaFinalizacion;
    private EstadoOrden estado;
    private String observaciones;
    private VehiculoResponse vehiculo;
    private List<OrdenServicioItemResponse> items;
    private BigDecimal total;
}

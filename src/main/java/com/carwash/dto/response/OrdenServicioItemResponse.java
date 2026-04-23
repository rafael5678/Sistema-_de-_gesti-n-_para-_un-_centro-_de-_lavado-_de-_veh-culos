package com.carwash.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class OrdenServicioItemResponse {
    private Long id;
    private Long servicioId;
    private String servicioNombre;
    private int cantidad;
    private BigDecimal precioAplicado;
    private BigDecimal subtotal;
    private String notas;
}

package com.carwash.dto.response;

import com.carwash.models.enums.MetodoPago;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PagoResponse {
    private Long id;
    private BigDecimal monto;
    private MetodoPago metodoPago;
    private LocalDateTime fechaPago;
    private String referencia;
    private boolean confirmado;
    private Long ordenId;
}

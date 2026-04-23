package com.carwash.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ServicioResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private String tipoServicio;
    private String precioDescripcion;
}

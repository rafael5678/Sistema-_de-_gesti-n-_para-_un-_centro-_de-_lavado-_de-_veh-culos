package com.carwash.dto.request;

import com.carwash.models.strategy.PrecioStrategy;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ServicioRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    private String descripcion;
    private String tipoServicio; // LAVADO_BASICO, etc.
    private PrecioStrategy estrategiaPrecio;
    
    // Subclass specific fields
    private Boolean incluyeAspirado;
    private Boolean incluyeEnceramiento;
    private Boolean incluyeAromatizante;
    private Integer numeroPasos;
    private String tipoProducto;
    private String productoUtilizado;
    private String recargoPorTamanio;
    private String marcaAceite;
    private Double litros;
}

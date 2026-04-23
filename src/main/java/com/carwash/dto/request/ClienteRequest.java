package com.carwash.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;
    
    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;
    
    @Email(message = "El email debe ser válido")
    private String email;
    
    @NotBlank(message = "El documento es obligatorio")
    private String documento;
}

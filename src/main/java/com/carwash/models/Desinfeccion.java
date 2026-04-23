package com.carwash.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("DESINFECCION")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Desinfeccion extends Servicio {
    private String productoUtilizado;
    private String recargoPorTamanio;
}

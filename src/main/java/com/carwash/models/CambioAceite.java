package com.carwash.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("CAMBIO_ACEITE")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class CambioAceite extends Servicio {
    private String marcaAceite;
    private double litros;
}

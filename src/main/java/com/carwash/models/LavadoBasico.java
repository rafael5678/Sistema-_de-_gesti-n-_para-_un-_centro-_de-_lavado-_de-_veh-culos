package com.carwash.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("LAVADO_BASICO")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class LavadoBasico extends Servicio {
    private boolean incluyeAspirado;
}

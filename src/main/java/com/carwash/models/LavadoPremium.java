package com.carwash.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("LAVADO_PREMIUM")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class LavadoPremium extends Servicio {
    private boolean incluyeEnceramiento;
    private boolean incluyeAromatizante;
}

package com.carwash.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("POLICHADO")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Polichado extends Servicio {
    private int numeroPasos;
    private String tipoProducto;
}

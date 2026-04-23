package com.carwash.models.enums;

import lombok.Getter;

@Getter
public enum TipoVehiculo {
    SEDAN(1.0),
    SUV(1.2),
    CAMIONETA(1.5),
    MOTO(0.8),
    BUS(2.5);

    private final double factor;

    TipoVehiculo(double factor) {
        this.factor = factor;
    }
}

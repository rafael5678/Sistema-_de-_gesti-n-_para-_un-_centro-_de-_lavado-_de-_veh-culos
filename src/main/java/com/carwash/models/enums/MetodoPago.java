package com.carwash.models.enums;

import lombok.Getter;

@Getter
public enum MetodoPago {
    EFECTIVO(false),
    TARJETA_CREDITO(true),
    TARJETA_DEBITO(true),
    TRANSFERENCIA(true),
    QR(true);

    private final boolean requiereReferencia;

    MetodoPago(boolean requiereReferencia) {
        this.requiereReferencia = requiereReferencia;
    }
}

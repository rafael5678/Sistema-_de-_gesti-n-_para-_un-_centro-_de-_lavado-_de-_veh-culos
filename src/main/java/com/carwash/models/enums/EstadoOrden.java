package com.carwash.models.enums;

public enum EstadoOrden {
    REGISTRADA, EN_PROCESO, FINALIZADA, ENTREGADA, CANCELADA;

    public boolean esFinal() {
        return this == FINALIZADA || this == ENTREGADA || this == CANCELADA;
    }

    public boolean permiteTransicion(EstadoOrden nuevo) {
        if (this == nuevo) return true;
        switch (this) {
            case REGISTRADA:
                return nuevo == EN_PROCESO || nuevo == CANCELADA;
            case EN_PROCESO:
                return nuevo == FINALIZADA || nuevo == CANCELADA;
            case FINALIZADA:
                return nuevo == ENTREGADA;
            case ENTREGADA:
            case CANCELADA:
                return false;
            default:
                return false;
        }
    }
}

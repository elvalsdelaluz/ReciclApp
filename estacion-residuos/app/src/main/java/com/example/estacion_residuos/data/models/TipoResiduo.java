package com.example.estacion_residuos.data.models;

public enum TipoResiduo {
    METAL("metal"),
    CARTON("carton"),
    PLASTICO("plastico");
    private String nombre;

    TipoResiduo(String nombre) {
    }

    public String getTipo(){return nombre;}

}

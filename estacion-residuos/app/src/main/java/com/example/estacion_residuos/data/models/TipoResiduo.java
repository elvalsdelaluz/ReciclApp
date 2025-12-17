package com.example.estacion_residuos.data.models;

import androidx.annotation.NonNull;

public enum TipoResiduo {
    METAL("Metal"),
    CARTON("Carton"),
    PLASTICO("Plastico"),
    PAPEL("Papel"),
    VIDRIO("Vidrio"),
    BASURA("Basura");
    private String nombre;

    TipoResiduo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString(){
        return this.nombre;
    }

}

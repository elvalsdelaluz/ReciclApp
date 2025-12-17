package com.example.estacion_residuos.data.models;

import androidx.annotation.NonNull;

public enum TipoResiduo {
    METAL("metal"),
    CARTON("carton"),
    PLASTICO("plastico"),
    PAPEL("papel"),
    VIDRIO("vidrio"),
    BASURA("basura");
    private String nombre;

    TipoResiduo(String nombre) {
    }

    @Override
    public String toString(){
        return this.nombre;
    }

}

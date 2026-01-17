package com.example.estacion_residuos.data.models;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;

import com.example.estacion_residuos.R;

public enum TipoResiduo {

    METAL("Metal", R.drawable.iron),
    CARTON("Carton", R.drawable.cardbox),
    PLASTICO("Plastico", R.drawable.plastic),
    PAPEL("Papel", R.drawable.ic_paper),
    VIDRIO("Vidrio", R.drawable.glass),
    BASURA("Basura", R.drawable.trash);

    private String nombre;

    @DrawableRes
    private final int iconRes;

    TipoResiduo(String nombre, @DrawableRes int iconRes) {
        this.nombre = nombre;
        this.iconRes = iconRes;
    }

    public int getIconRes() {return iconRes;}

    @Override
    public String toString() {
        return this.nombre;
    }

    public static boolean aValidType(String value) {
        for (TipoResiduo tipo : TipoResiduo.values()) {
            if (tipo.name().equals(value) || tipo.nombre.equals(value)) {
                return true;
            }
        }
        return false;
    }

    public static TipoResiduo from(String value) {
        for (TipoResiduo tipo : TipoResiduo.values()) {
            if (tipo.name().equalsIgnoreCase(value)
                    || tipo.nombre.equalsIgnoreCase(value)) {
                return tipo;
            }
        }
        return BASURA;
    }
}

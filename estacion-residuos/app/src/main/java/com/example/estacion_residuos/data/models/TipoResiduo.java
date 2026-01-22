package com.example.estacion_residuos.data.models;

import androidx.annotation.DrawableRes;
import com.example.estacion_residuos.R;

public enum TipoResiduo {

    METAL("Metal", R.drawable.icon_metal),
    CARTON("Carton", R.drawable.icon_carton),
    PLASTICO("Plastico", R.drawable.icon_plastic),
    PAPEL("Papel", R.drawable.icon_papel),
    VIDRIO("Vidrio", R.drawable.icon_glass),
    BASURA("Basura", R.drawable.icon_trash);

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

package com.techlab.articulos.enums;

import java.util.Arrays;
import java.util.List;

public enum TipoArticulo {
    ALIMENTICIO("Alimenticio", "a"), ELECTRONICO("Electrónico", "e");

    private String inicial;
    private String descripcion;

    private TipoArticulo(String descripcion, String inicial) {
        this.descripcion = descripcion;
        this.inicial = inicial;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getInicial() {
        return inicial;
    }

    public String getDescripcionInicial(){
        return String.format("%s (%s)", this.descripcion, this.inicial);
    }

    public static List<String> getIniciales() {
        return Arrays.asList(ALIMENTICIO.getInicial(), ELECTRONICO.getInicial());
    }

    public static TipoArticulo getTipoPorInicial(String inicial) {
        for (TipoArticulo tipo : TipoArticulo.values()) {
            if (tipo.getInicial().equalsIgnoreCase(inicial)) {
                return tipo;
            }
        }
        return null;
    }
}

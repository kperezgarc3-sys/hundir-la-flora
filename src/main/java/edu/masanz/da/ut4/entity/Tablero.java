package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

import java.util.SplittableRandom;

public class Tablero {
    private int anchura;
    private int altura;
    private String nombreJugador;
    private Barco barco1, barco2, barco3;

    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = Util.ANCHURA_TABLERO;
        this.altura = Util.ALTURA_TABLERO;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar(Barco barco){
        if (barco.getFila() < 0){ return false; }
        if (barco.getFila() >= Util.ALTURA_TABLERO){ return false; }
        if (barco.getColumna() < 0){ return false; }
        if (barco.getColumna() >= Util.ANCHURA_TABLERO){ return false; }
        if (barco.isVertical()){
            //if (barco.getFila() + barco.getLongitud()){ return false; }
        }
        return true;
    }
}

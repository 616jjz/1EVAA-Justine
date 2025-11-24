package org.example;

public class Cumple_agenda {

    private final String NOMBRE;
    private final int DIA;
    private final int MES;

    public Cumple_agenda(String nombre, int dia, int mes) {
        this.NOMBRE = nombre;
        this.DIA = dia;
        this.MES = mes;
    }

    public String GetNombre() {
        return NOMBRE;
    }

    public int getDia() {
        return DIA;
    }

    public int getMes() {
        return MES;
    }
}

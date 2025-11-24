package org.example;

public class Cumple_agenda {

    private String NOMBRE;
    private int dia;
    private int mes;

    public Cumple_agenda(String nombre, int dia, int mes) {
        this.NOMBRE = nombre;
        this.dia = dia;
        this.mes = mes;
    }

    public String GetNombre() {
        return NOMBRE;
    }

    public int GetDia() {
        return dia;
    }

    public int GetMes() {
        return mes;
    }
}

package org.example;

import java.util.ArrayList;
import java.util.List;

public class cumple_repository {
    /**
     * @author sergiolozanoprofe
     */

    private List<Cumple_agenda> LISTA = new ArrayList<>();

    public List<Cumple_agenda> GetLista() {
        return LISTA;
    }

    public void AddCumple(Cumple_agenda cumple) {
        LISTA.add(cumple);
    }

    public Cumple_agenda BuscarPorNombre(String nombre) {
        for (Cumple_agenda c : LISTA) {
            if (c.GetNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public List<Cumple_agenda> BuscarPorDia(int dia) {
        List<Cumple_agenda> resultado = new ArrayList<>();
        for (Cumple_agenda c : LISTA) {
            if (c.GetDia() == dia) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean EliminarPorNombre(String nombre) {
        Cumple_agenda encontrado = BuscarPorNombre(nombre);
        if (encontrado != null) {
            LISTA.remove(encontrado);
            return true;
        }
        return false;
    }
}

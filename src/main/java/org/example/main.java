package org.example;

import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumple_repository REPO = new cumple_repository();
        Scanner SC = new Scanner(System.in);
        boolean SALIR = false;

        while (!SALIR) {

            System.out.println("\n=== AGENDA ===");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por día");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Añadir");
            System.out.println("5. Eliminar");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            String opcion = SC.nextLine();

            switch (opcion) {

                case "1":
                    extracted(REPO.GetLista(), "Vacío.");
                    break;

                case "2":
                    extracted(SC, REPO);
                    break;

                case "3":
                    extracted1(SC, REPO);
                    break;

                case "4":
                    extracted("Nombre: ");
                    String NOMBRE = SC.nextLine();
                    extracted("Día: ");
                    int D = Integer.parseInt(SC.nextLine());
                    extracted("Mes: ");
                    int M = Integer.parseInt(SC.nextLine());

                    REPO.AddCumple(new Cumple_agenda(NOMBRE, D, M));
                    break;

                case "5":
                    extracted("Nombre a eliminar: ");
                    String NOMBRE_ELIM = SC.nextLine();
                    REPO.EliminarPorNombre(NOMBRE_ELIM);
                    break;

                case "6":
                    SALIR = true;
                    break;
            }
        }
    }

    public static void extracted(String s) {
        System.out.print(s);
    }

    public static void extracted(String s) {
        System.out.print(s);
    }

    public static void extracted(String s) {
        System.out.print(s);
    }

    public static void extracted(String s) {
        System.out.print(s);
    }

    public static void extracted1(Scanner SC, cumple_repository REPO) {
        System.out.print("Nombre: ");
        String NOMBRE_BUSCAR = SC.nextLine();
        Cumple_agenda encontrado = REPO.BuscarPorNombre(NOMBRE_BUSCAR);

        if (encontrado == null) {
            System.out.println("No encontrado.");
        } else {
            System.out.println(encontrado.GetNombre() + ": " +
                    encontrado.GetDia() + "/" + encontrado.GetMes());
        }
    }

    public static void extracted(Scanner SC, cumple_repository REPO) {
        System.out.print("Día: ");
        int DIA = Integer.parseInt(SC.nextLine());
        List<Cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

        if (porDia.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            for (Cumple_agenda c : porDia) {
                System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
            }
        }
    }

    public static void extracted(List<Cumple_agenda> REPO, String x) {
        List<Cumple_agenda> lista = REPO;
        if (lista.isEmpty()) {
            System.out.println(x);
        } else {
            for (Cumple_agenda c : lista) {
                System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
            }
        }
    }
}

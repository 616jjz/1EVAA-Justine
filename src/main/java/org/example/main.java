package org.example;

import java.util.List;
import java.util.Scanner;

public class main {
    /**
     * @author sergiolozanoprofe
     */

    public static void main(String[] args) {

        cumple_repository REPO = new cumple_repository();
        Scanner SC = new Scanner(System.in);
        boolean SALIR = false;

        while (!SALIR) {

            System.out.println("\n=== AGENDA ===");
            /**
             *  imprime "\n=== AGENDA ==="
             */
            System.out.println("1. Listar");
            /**
             * imrpime 1. Listar
             */
            System.out.println("2. Buscar por día");
            /**
             * imrpime 2. Buscar por dia
             */
            System.out.println("3. Buscar por nombre");
            /**
             * imprime buscar por nombre
             */
            System.out.println("4. Añadir");
            /**
             * imprime añadir
             */
            System.out.println("5. Eliminar");
            /**
             * imprime 5. Eliminar
             */
            System.out.println("6. Salir");
            /**
             * imprime salir
             */
            System.out.print("Opción: ");
            /**
             * imprime opcion
             */

            String opcion = SC.nextLine();

            switch (opcion) {
                /**
                 * estructura de control de flujo que selecciona uno de varios bloques de código para ejecutar en función del valor de una expresión
                 */
                case "1":
                    /**
                     * Te da la 1 opcion del menu
                     */
                    List<Cumple_agenda> lista = REPO.GetLista();
                    /**
                     * representa una colección ordenada de elementos que se pueden duplicar y a la que se puede acceder a través de un índice
                     */
                    if (lista.isEmpty()) {
                        System.out.println("Vacío.");
                        /**
                         * Imrpime vacio
                         */
                    } else {
                        for (Cumple_agenda c : lista) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "2":
                    /**
                     * Te da la 2 opcion del menu
                     */
                    System.out.print("Día: ");
                    /**
                     * imprime dia
                     */
                    int DIA = Integer.parseInt(SC.nextLine());
                    List<Cumple_agenda> porDia = REPO.BuscarPorDia(DIA);

                    if (porDia.isEmpty()) {
                        System.out.println("Sin resultados.");
                        /**
                         * imprime sin resultados
                         */
                    } else {
                        for (Cumple_agenda c : porDia) {
                            System.out.println(c.GetNombre() + ": " + c.GetDia() + "/" + c.GetMes());
                        }
                    }
                    break;

                case "3":
                    /**
                     * Te da la 3 opcion del menu
                     */
                    System.out.print("Nombre: ");
                    /**
                     * imprime nombre
                     */
                    String NOMBRE_BUSCAR = SC.nextLine();
                    Cumple_agenda encontrado = REPO.BuscarPorNombre(NOMBRE_BUSCAR);

                    if (encontrado == null) {
                        System.out.println("No encontrado.");
                        /**
                         * imprime encontrado
                         */
                    } else {
                        System.out.println(encontrado.GetNombre() + ": " +
                                encontrado.GetDia() + "/" + encontrado.GetMes());
                    }
                    break;

                case "4":
                    /**
                     * Te da la 4 opcion del menu
                     */
                    System.out.print("Nombre: ");
                    /**
                     * imprime nombre
                     */
                    String NOMBRE = SC.nextLine();
                    System.out.print("Día: ");
                    int d = Integer.parseInt(SC.nextLine());
                    System.out.print("Mes: ");
                    /**
                     * imprime mes
                     */
                    int m = Integer.parseInt(SC.nextLine());

                    REPO.AddCumple(new Cumple_agenda(NOMBRE, d, m));
                    break;

                case "5":
                    /**
                     * te da la 5 opcion del menu
                     */
                    System.out.print("Nombre a eliminar: ");
                    /**
                     * imprime nombre a eliminar
                     */
                    String NOMBRE_ELIM = SC.nextLine();
                    REPO.EliminarPorNombre(NOMBRE_ELIM);
                    break;

                case "6":
                    /**
                     * te da la 6 opcion del menu
                     */
                    SALIR = true;
                    /**
                     * si es true sale del menu
                     */
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + opcion);
            }
        }
    }
}

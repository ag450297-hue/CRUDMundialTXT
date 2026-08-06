package co.edu.unbosque;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        Crud crud = new Crud();

        int opcion;

        do {

            System.out.println();
            System.out.println("==============================");
            System.out.println("       CRUD MUNDIAL");
            System.out.println("==============================");
            System.out.println("1. Crear registro");
            System.out.println("2. Listar registros");
            System.out.println("3. Buscar registro");
            System.out.println("4. Editar registro");
            System.out.println("5. Desactivar registro");
            System.out.println("6. Salir");
            System.out.println("==============================");

            System.out.print("Seleccione una opción: ");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    crud.crear();
                    break;

                case 2:
                    crud.listar();
                    break;

                case 3:
                    crud.buscar();
                    break;

                case 4:
                    crud.editar();
                    break;

                case 5:
                    crud.desactivar();
                    break;

                case 6:
                    System.out.println(
                            "Programa finalizado."
                    );
                    break;

                default:
                    System.out.println(
                            "Opción incorrecta."
                    );
            }

        } while (opcion != 6);

        leer.close();
    }
}
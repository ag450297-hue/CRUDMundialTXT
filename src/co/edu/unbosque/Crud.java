package co.edu.unbosque;

import java.util.ArrayList;
import java.util.Scanner;

public class Crud {

    private ArrayList<Mundial> lista;
    private Archivo archivo;
    private Scanner leer;

    public Crud() {

        archivo = new Archivo();

        lista = archivo.leerArchivo();

        leer = new Scanner(System.in);
    }


    // =========================
    // BUSCAR POR ID
    // =========================

    public Mundial buscarPorId(int id) {

        for (Mundial mundial : lista) {

            if (mundial.getId() == id) {

                return mundial;
            }
        }

        return null;
    }


    // =========================
    // CREAR
    // =========================

    public void crear() {

        System.out.println("\n===== CREAR REGISTRO =====");

        System.out.print("Ingrese ID: ");
        int id = leer.nextInt();
        leer.nextLine();

        // Validar duplicado
        if (buscarPorId(id) != null) {

            System.out.println(
                    "ERROR: Ya existe un registro con el ID " + id
            );

            return;
        }

        System.out.print("Ingrese año: ");
        int anio = leer.nextInt();
        leer.nextLine();

        System.out.print("Ingrese país: ");
        String pais = leer.nextLine();

        System.out.print("Ingrese campeón: ");
        String campeon = leer.nextLine();

        System.out.print("Ingrese subcampeón: ");
        String subcampeon = leer.nextLine();


        Mundial nuevo = new Mundial(
                id,
                anio,
                pais,
                campeon,
                subcampeon,
                "ACTIVO"
        );


        lista.add(nuevo);

        archivo.guardarArchivo(lista);

        System.out.println(
                "Registro creado correctamente."
        );
    }


    // =========================
    // LEER TODOS
    // =========================

    public void listar() {

        System.out.println(
                "\n===== LISTA DE REGISTROS ====="
        );

        if (lista.isEmpty()) {

            System.out.println(
                    "No existen registros."
            );

            return;
        }

        for (Mundial mundial : lista) {

            System.out.println(
                    mundial
            );
        }

        System.out.println(
                "\nTotal de registros: " + lista.size()
        );
    }


    // =========================
    // BUSCAR
    // =========================

    public void buscar() {

        System.out.println(
                "\n===== BUSCAR REGISTRO ====="
        );

        System.out.print(
                "Ingrese ID: "
        );

        int id = leer.nextInt();
        leer.nextLine();


        Mundial mundial = buscarPorId(id);


        if (mundial == null) {

            System.out.println(
                    "Registro no encontrado."
            );

        } else {

            mostrarMundial(mundial);
        }
    }


    // =========================
    // EDITAR
    // =========================

    public void editar() {

        System.out.println(
                "\n===== EDITAR REGISTRO ====="
        );

        System.out.print(
                "Ingrese ID: "
        );

        int id = leer.nextInt();
        leer.nextLine();


        Mundial mundial = buscarPorId(id);


        if (mundial == null) {

            System.out.println(
                    "Registro no encontrado."
            );

            return;
        }


        System.out.println(
                "\nRegistro actual:"
        );

        mostrarMundial(mundial);


        System.out.print(
                "\nNuevo año: "
        );

        int nuevoAnio = leer.nextInt();
        leer.nextLine();


        System.out.print(
                "Nuevo país: "
        );

        String nuevoPais =
                leer.nextLine();


        System.out.print(
                "Nuevo campeón: "
        );

        String nuevoCampeon =
                leer.nextLine();


        System.out.print(
                "Nuevo subcampeón: "
        );

        String nuevoSubcampeon =
                leer.nextLine();


        mundial.setAnio(nuevoAnio);
        mundial.setPais(nuevoPais);
        mundial.setCampeon(nuevoCampeon);
        mundial.setSubcampeon(nuevoSubcampeon);


        archivo.guardarArchivo(lista);


        System.out.println(
                "Registro editado correctamente."
        );
    }


    // =========================
    // DESACTIVAR
    // =========================

    public void desactivar() {

        System.out.println(
                "\n===== DESACTIVAR REGISTRO ====="
        );

        System.out.print(
                "Ingrese ID: "
        );

        int id = leer.nextInt();
        leer.nextLine();


        Mundial mundial = buscarPorId(id);


        if (mundial == null) {

            System.out.println(
                    "Registro no encontrado."
            );

            return;
        }


        if (mundial.getEstado()
                .equalsIgnoreCase("INACTIVO")) {

            System.out.println(
                    "El registro ya se encuentra INACTIVO."
            );

            return;
        }


        mundial.setEstado(
                "INACTIVO"
        );


        archivo.guardarArchivo(lista);


        System.out.println(
                "Registro desactivado correctamente."
        );
    }


    // =========================
    // MOSTRAR UN REGISTRO
    // =========================

    private void mostrarMundial(
            Mundial mundial) {

        System.out.println(
                "ID: " + mundial.getId()
        );

        System.out.println(
                "Año: " + mundial.getAnio()
        );

        System.out.println(
                "País: " + mundial.getPais()
        );

        System.out.println(
                "Campeón: " + mundial.getCampeon()
        );

        System.out.println(
                "Subcampeón: " + mundial.getSubcampeon()
        );

        System.out.println(
                "Estado: " + mundial.getEstado()
        );
    }
}
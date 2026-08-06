package co.edu.unbosque;

import java.io.*;
import java.util.ArrayList;

public class Archivo {

    private final String nombreArchivo = "mundiales.txt";

    // LEER todos los registros del archivo
    public ArrayList<Mundial> leerArchivo() {

        ArrayList<Mundial> lista = new ArrayList<>();

        File archivo = new File(nombreArchivo);

        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(";");

                if (datos.length == 6) {

                    int id = Integer.parseInt(datos[0]);
                    int anio = Integer.parseInt(datos[1]);
                    String pais = datos[2];
                    String campeon = datos[3];
                    String subcampeon = datos[4];
                    String estado = datos[5];

                    Mundial mundial = new Mundial(
                            id,
                            anio,
                            pais,
                            campeon,
                            subcampeon,
                            estado
                    );

                    lista.add(mundial);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
        }

        return lista;
    }


    // GUARDAR todos los registros
    public void guardarArchivo(ArrayList<Mundial> lista) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(nombreArchivo))) {

            for (Mundial mundial : lista) {

                bw.write(mundial.toString());
                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error guardando el archivo: " + e.getMessage()
            );
        }
    }
}
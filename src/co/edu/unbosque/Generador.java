package co.edu.unbosque;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Generador {

    public static void main(String[] args) {

        String[] paises = {
                "Colombia",
                "Argentina",
                "Brasil",
                "Uruguay",
                "España",
                "Francia",
                "Alemania",
                "Italia",
                "Portugal",
                "Mexico",
                "Chile",
                "Ecuador",
                "Peru",
                "Japon",
                "Corea del Sur"
        };

        String[] equipos = {
                "Colombia",
                "Argentina",
                "Brasil",
                "Uruguay",
                "España",
                "Francia",
                "Alemania",
                "Italia",
                "Portugal",
                "Inglaterra"
        };


        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter("mundiales.txt"))) {


            for (int i = 1; i <= 5000; i++) {

                int anio =
                        1930 + (i % 97);

                String pais =
                        paises[i % paises.length];

                String campeon =
                        equipos[i % equipos.length];

                String subcampeon =
                        equipos[(i + 1) % equipos.length];


                String registro =
                        i + ";" +
                                anio + ";" +
                                pais + ";" +
                                campeon + ";" +
                                subcampeon + ";" +
                                "ACTIVO";


                bw.write(registro);

                bw.newLine();
            }


            System.out.println(
                    "Archivo creado correctamente."
            );

            System.out.println(
                    "Se generaron 5000 registros."
            );


        } catch (IOException e) {

            System.out.println(
                    "Error creando archivo: "
                            + e.getMessage()
            );
        }
    }
}
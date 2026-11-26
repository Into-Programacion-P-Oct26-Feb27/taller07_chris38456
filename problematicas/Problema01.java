

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete7;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Problema01 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String posicion;
        int edad;
        double estatura;

        int contador = 0;
        int sumaEdades = 0;
        double sumaEstaturas = 0;

        String listadoJugadores = "";
        String listadoEdades = "";
        String salir = "no";

        while (!salir.equals("si")) {
            contador = contador + 1;

            System.out.println("Ingrese el nombre del jugador:");
            nombre = entrada.nextLine();

            System.out.println("Ingrese la posición en el campo de juego:");
            posicion = entrada.nextLine();

            System.out.println("Ingrese la edad:");
            edad = entrada.nextInt();

            System.out.println("Ingrese la estatura:");
            estatura = entrada.nextDouble();
            entrada.nextLine(); // Limpia el salto de línea pendiente

            sumaEdades = sumaEdades + edad;
            sumaEstaturas = sumaEstaturas + estatura;

            listadoJugadores = String.format("%s%d. %s -%s-, edad %d, estatura %.2f\n",
                    listadoJugadores, contador, nombre, posicion, edad, estatura);

            listadoEdades = String.format("%s%d\n", listadoEdades, edad);

            System.out.println("Desea salir del ciclo, ingrese si.");
            salir = entrada.nextLine();
        }

        double promedioEdades = (double) sumaEdades / contador;
        double promedioEstaturas = sumaEstaturas / contador;

        String reporteFinal = String.format(
                "Listado de Jugadores\n%sListado de Edades\n%sPromedio de edades:  %.1f\nPromedio de estaturas: %.2f",
                listadoJugadores, listadoEdades, promedioEdades, promedioEstaturas);

        System.out.println(reporteFinal);
    }
}

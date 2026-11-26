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
public class Problema02 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int contador = 1;
        int limite = 10;
        int numero;
        String reporte = "";

        while (contador <= limite) {
            numero = contador * (contador + 1);
            reporte = String.format("%s%d\n", reporte, numero);
            contador = contador + 1;
        }

        System.out.printf("%s", reporte);
    }
}

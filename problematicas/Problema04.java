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
public class Problema04 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int contador = 1;
        int limite = 8;
        int numerador = 1;
        int denominador = 3;
        String signo;
        String reporte = "";

        while (contador <= limite) {
            if (contador == 1) {
                reporte = String.format("%s%d ", reporte, numerador);
            } else {
                if (contador % 2 == 0) {
                    signo = "-";
                } else {
                    signo = "+";
                }
                reporte = String.format("%s%s %d/%d ", reporte, signo, numerador, denominador);
                denominador = denominador + 2;
            }

            contador = contador + 1;
        }

        System.out.println(reporte);
    }
}
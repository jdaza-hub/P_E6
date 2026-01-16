/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadvector6;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class EntradaUsuario {
    private Scanner sc = new Scanner(System.in);

    public String pedirNombre() {
        System.out.print("Ingrese el nombre del estudiante: ");
        return sc.nextLine();
    }

    public double[] pedirNotas() {
        System.out.print("¿Cuántas notas ingresará?: ");
        int cant = sc.nextInt();
        double[] notas = new double[cant];
        for (int i = 0; i < cant; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
        return notas;
    }
}

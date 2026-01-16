/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadvector6;

/**
 *
 * @author user
 */
public class ProcesadorDeNotas implements CalculoAcademico {
    @Override
    public double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double n : notas) suma += n;
        return notas.length > 0 ? suma / notas.length : 0;
    }

    @Override
    public void filtrarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 8) notas[i] = 0; // Regla del ejercicio
        }
    }
}
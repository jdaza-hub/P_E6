/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadvector6;

/**
 *
 * @author user
 */
public class Reporte {
    public void mostrarResultados(Estudiante e, double[] notas, double promedio) {
        System.out.println("\n--- RESULTADOS FINALES ---");
        System.out.println("Estudiante: " + e.getNombre());
        System.out.print("Notas (menores a 8 puestas en 0): ");
        for (double n : notas) System.out.print("[" + n + "] ");
        System.out.println("\nPromedio Actualizado: " + promedio);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadvector6;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class ActividadVector6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   EntradaUsuario entrada = new EntradaUsuario();
        CalculoAcademico procesador = new ProcesadorDeNotas();
        Reporte reporte = new Reporte();

        
        String nombre = entrada.pedirNombre();
        Estudiante est = new Estudiante(nombre);

        
        double[] notas = entrada.pedirNotas();

       
        procesador.filtrarNotas(notas);
        double promedio = procesador.calcularPromedio(notas);

        
        reporte.mostrarResultados(est, notas, promedio);
    }
}
        
    
    


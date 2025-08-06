/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package calificaciones2;

import java.util.Scanner;

/**
 *
 * @author Scrappy Doo Coco
 */
public class Calificaciones2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     // TODO code application logic here
        int n; // Numero de estudiantes.
        CAlumno [] nom = new CAlumno[50]; // Arreglo de objetos
        n = leeArreglo(nom);
        System.out.println("Calificaciones ingresadas: ");
        escribeArreglo(nom, n);
        clasifica(nom, n);
        System.out.println("Calificaciones ordenadas por nombre: ");
        escribeArreglo(nom, n);
    }
    
    public static int leeArreglo(CAlumno[] arAl) {
        int na;
        final String Termina = "FIN";
        for (na = 0; ; na ++) {
            arAl[na] = new CAlumno(Termina);
            arAl[na].lectura(na);
            if (arAl[na].getNombre().equalsIgnoreCase(Termina)) break;
        }
        return na;
    }
    
    public static void escribeArreglo(CAlumno[] arAl, int n) {
        System.out.println("NOMBRE          NOTA      OBSERVACION");
        for (int i = 0; i < n; i ++)
            arAl[i].escritura();
        System.out.println();
    }
    
    public static void clasifica(CAlumno[] arAl, int n) {
        int i, j;
        for (i = 0; i < n - 1; i ++)
           for (j = i + 1; j < n; j ++)
               if (arAl[i].getNombre().compareToIgnoreCase(arAl[j].getNombre()) > 0) {
                   CAlumno aux = arAl[i];
                   arAl[i] = arAl[j];
                   arAl[j] = aux;
               }
    }
    
}

class CAlumno {
    // Atributos:
    private String Nombre, Termina;
    private float Nota;
    
    // Metodos:
    public CAlumno(String f) {
        Termina = f;
    }

    public String getNombre() {
        return Nombre;
    }
    
    public void lectura(int na) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre(" + (na + 1) + ") (terminar lectura = " + Termina + "): ");
        Nombre = sc.nextLine();
        if (!Nombre.equalsIgnoreCase(Termina)) {
           System.out.print("Nota de " + Nombre + " = " );
           Nota = sc.nextFloat();
           sc.nextLine(); // Limpia el buffer de lectura
        }
    }
    
    public void escritura() {
       System.out.println(Nombre + "   " + Nota + "   " + (Nota < 14 ? "REPRUEBA" : "APRUEBA"));
    }
}

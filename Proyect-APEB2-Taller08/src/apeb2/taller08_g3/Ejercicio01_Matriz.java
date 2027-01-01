
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 01: "Dada una matriz cuadrada (m X m) de valores enteros aleatorios,
 * desarrollar su procesamiento para presentar los elementos:

De la diagonal principal.
De la diagonal segundaria.
Ubicados bajo la diagonal principal.
Ubicados sobre la diagonal principal.
Ubicados bajo la diagonal secundaria.
Ubicados sobre la diagonal secundaria."
 * @author Diego Loaiza, Andy Correa
 * @version 1.0
 */

public class Ejercicio01_Matriz {
    public static void main(String[] args) {
        Random ale = new Random();
        Scanner tcl = new Scanner(System.in);
        int m;
        System.out.print("Ingrese el tamaño de la matriz: ");
        m = tcl.nextInt();
        int[][] matriz = new int[m][m];
        System.out.println("\n -------MATRIZ RESULTANTE-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                matriz[f][c] = ale.nextInt(100);
                System.out.printf(matriz[f][c] + "\t");
            }
            System.out.println("");
        }
        System.out.println("\n -------DIAGONAL PRINCIPAL-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (c == f)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");
        System.out.println("\n -------DIAGONAL SECUNDARIA-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (f+c == m-1)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");
        System.out.println("\n -------DATOS SOBRE LA DIAGONAL PRINCIPAL-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (f-c < 0)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");
        System.out.println("\n -------DATOS DEBAJO LA DIAGONAL PRINCIPAL-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (f-c > 0)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");
        System.out.println("\n -------DATOS SOBRE LA DIAGONAL SECUNDARIA-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (f+c < m-1)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");
        System.out.println("\n -------DATOS DEBAJO LA DIAGONAL SECUNDARIA-------");
        for (int f = 0; f < m; f++) {
            for (int c = 0; c < m; c++) {
                if (f+c > m-1)
                    System.out.print(matriz [f][c] + "\t");
            }
        }
        System.out.println("");     
            
    }
}

/***
 * EVIDENCIA DEL RUN:
 -------MATRIZ RESULTANTE-------
48	93	62	16	
16	81	45	17	
47	91	3	89	
7	83	68	75	

 -------DIAGONAL PRINCIPAL-------
48	81	3	75	

 -------DIAGONAL SECUNDARIA-------
16	45	91	7	

 -------DATOS SOBRE LA DIAGONAL PRINCIPAL-------
93	62	16	45	17	89	

 -------DATOS DEBAJO LA DIAGONAL PRINCIPAL-------
16	47	91	7	83	68	

 -------DATOS SOBRE LA DIAGONAL SECUNDARIA-------
48	93	62	16	81	47	

 -------DATOS DEBAJO LA DIAGONAL SECUNDARIA-------
17	3	89	83	68	75	
BUILD SUCCESSFUL (total time: 0 seconds)

 */
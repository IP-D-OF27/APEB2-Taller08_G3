
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 02: "Dadas dos matrices (cuadradas y/o rectangulares) de valores 
 * enteros aleatorios, desarrollar su procesamiento para calcular y presentar:

La suma de las dos matrices (considerar las restricciones matemáticas para ello).
La multiplicación de las dos matrices (considerar las reglas matemáticas para ello)."
 * @author Diego Loaiza, Andy Correa
 * @version 1.0
 */

public class Ejercicio02_OperacionesMatrices {
    public static void main(String[] args) {
        Random ale = new Random();
        Scanner tcl = new Scanner(System.in);
        int fa, ca, fb, cb;
        System.out.print("Ingrese las filas de la matriz A: ");
        fa = tcl.nextInt();
        System.out.print("Ingrese las columnas de la matriz A: ");
        ca = tcl.nextInt();
        System.out.print("Ingrese las filas de la matriz B: ");
        fb = tcl.nextInt();
        System.out.print("Ingrese las columnas de la matriz B: ");
        cb = tcl.nextInt();
        int[][] A = new int[fa][ca];
        int[][] B = new int[fb][cb];
        for (int f = 0; f < fa; f++) {
            for (int c = 0; c < ca; c++) {
                A[f][c] = ale.nextInt(100);
            }
        }
        for (int f = 0; f < fb; f++) {
            for (int c = 0; c < cb; c++) {
                B[f][c] = ale.nextInt(100);
            }
        }
        System.out.println("");
        System.out.println("--------SUMA DE MATRICES--------");
        if (fa == fb && ca == cb){
        //Aqui te aviso Andy, los tamaños deben ser iguales para poder sumarlos
            int[][] suma = new int[fa][ca];
            for (int f = 0; f < fa; f++) {
                for (int c = 0; c < ca; c++) {
                    suma[f][c] = A[f][c] + B[f][c];
                }
            }
            System.out.println("--------MATRIZ RESULTANTE--------");
            for (int f = 0; f < fa; f++) {
                for (int c = 0; c < ca; c++) {
                    System.out.print(suma[f][c] + "\t");
                }
                System.out.println("");
                
            }
        }
        else
            System.out.println("No se pueden sumar estas matrices");
        System.out.println("");
        System.out.println("--------MULTIPLICAION DE MATRICES--------");
        if (ca == fb){
        //Aca deben ser igual estos dos datos para la multiplicacion, y el valor
        // resultante son lo que sobre, siendo practicos, deben ser iguales el interior
        // y se queda con lo exterior
            int[][] mult = new int[fa][cb];
            for (int f = 0; f < fa; f++) {
                for (int c = 0; c < cb; c++) {
                    mult[f][c]= 0;
                    for (int i = 0; i < ca; i++) {
                        mult[f][c] = mult[f][c] + A[f][i] + B[i][c];
                    }
                }
            }
            for (int f = 0; f < fa; f++) {
                for (int c = 0; c < cb; c++) {
                    System.out.print(mult[f][c] + "\t");
                }
                System.out.println("");
            }
        }
        else
            System.out.println("No se pueden multiplar estas matrices");
    }
}

/***
 * EVIDENCIA DEL RUN:
Ingrese las filas de la matriz A: 3
Ingrese las columnas de la matriz A: 5
Ingrese las filas de la matriz B: 5
Ingrese las columnas de la matriz B: 3

--------SUMA DE MATRICES--------
No se pueden sumar estas matrices

--------MULTIPLICAION DE MATRICES--------
623	473	443	
579	429	399	
681	531	501	
BUILD SUCCESSFUL (total time: 3 seconds)
 */
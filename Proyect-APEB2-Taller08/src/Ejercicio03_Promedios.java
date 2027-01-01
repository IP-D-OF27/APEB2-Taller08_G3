
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 03: "El primer ciclo paralelo C, cuenta con 28 estudiantes, 
 * de los cuáles al finalizar el periodo, la Dirección de la carrera de 
 * Computación a solicitado las siguientes estadísticas de la materia 
 * INTRODUCCIÓN A LA PROGRAMACIÓN en función a los promedios por estudiante, 
 * dichos promedios se deben calcular (ponderar, ya que el docente ingresa 
 * todo sobre 10pts.) de 3 calificaciones (ACD que representa el 35% de la nota, 
 * APE del 35% y la nota del AA con un peso del 30%). En resumen, los 
 * requerimientos son los siguientes:

Registre los nombres de cada estudiante de dicho paralelo.
Genere aleatoriamente las notas ACD, APE, AA, para cada uno de los 28 
* estudiantes de 0-10 pts.
Calcule el promedio de cada uno de los estudiantes del paralelo dada la 
* siguiente ponderación: ACD->35%, APE->35%, y el AA->30%.
Obtenga el promedio del curso, del paralelo C.
Liste los nombres de los estudiantes y su nota, que hayan obtenido un 
* promedio por encima del promedio del curso.
Liste los nombres de los estudiantes y su nota, que hayan obtenido un 
* promedio por debajo del promedio del curso.
Muestre el estudiante con su calificación, si es el del mayor promedio 
* (el más alto de la clase).
Muestre el estudiante con su calificación, si es el del menor promedio 
* (el más bajo de la clase)."
 * @author Diego Loaiza, Andy Correa
 * @version 1.0
 */

public class Ejercicio03_Promedios {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random(); 
        String[] nombres = new String[28];
        double[] ACD = new double[28];
        double[] APE = new double[28];
        double[] AA = new double[28];
        double[] promedio = new double[28];
        double suma = 0, promCurso, mayor = 0, menor = 10;
        int posMayor = 0, posMenor = 0;
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
            nombres[i] = tcl.nextLine();
            ACD[i] = ale.nextDouble() * 10;
            APE[i] = ale.nextDouble() * 10;
            AA[i] = ale.nextDouble() * 10;
            promedio[i] = (ACD[i] * 0.35) + (APE[i] * 0.35) + (AA[i] * 0.30);
            suma = suma + promedio[i];
            if (promedio[i] > mayor) {
                mayor = promedio[i];
                posMayor = i;
            }
            if (promedio[i] < menor) {
                menor = promedio[i];
                posMenor = i;
            }
        }
        promCurso = suma / 28;
        System.out.printf("%nPromedio del curso: %.2f%n", promCurso);
        System.out.println("\nESTUDIANTES SOBRE EL PROMEDIO:");
        for (int i = 0; i < 28; i++) {
            if (promedio[i] > promCurso) {
                System.out.printf("%s: %.2f%n", nombres[i], promedio[i]);
            }
        }
        System.out.println("\nESTUDIANTES BAJO EL PROMEDIO:");
        for (int i = 0; i < 28; i++) {
            if (promedio[i] < promCurso) {
                System.out.printf("%s: %.2f%n", nombres[i], promedio[i]);
            }
        }
        System.out.println("\nESTUDIANTE CON MAYOR PROMEDIO:");
        System.out.printf("%s: %.2f%n", nombres[posMayor], mayor);
        System.out.println("\nESTUDIANTE CON MENOR PROMEDIO:");
        System.out.printf("%s: %.2f%n", nombres[posMenor], menor);
    }
}

/***
 * EVIDENCIA DEL RUN:
Ingrese el nombre del estudiante 1: a
Ingrese el nombre del estudiante 2: b
Ingrese el nombre del estudiante 3: c
Ingrese el nombre del estudiante 4: d
Ingrese el nombre del estudiante 5: e
Ingrese el nombre del estudiante 6: f
Ingrese el nombre del estudiante 7: g
Ingrese el nombre del estudiante 8: h
Ingrese el nombre del estudiante 9: i
Ingrese el nombre del estudiante 10: j
Ingrese el nombre del estudiante 11: k
Ingrese el nombre del estudiante 12: l
Ingrese el nombre del estudiante 13: m
Ingrese el nombre del estudiante 14: n
Ingrese el nombre del estudiante 15: o
Ingrese el nombre del estudiante 16: p
Ingrese el nombre del estudiante 17: q
Ingrese el nombre del estudiante 18: r
Ingrese el nombre del estudiante 19: s
Ingrese el nombre del estudiante 20: t
Ingrese el nombre del estudiante 21: u
Ingrese el nombre del estudiante 22: v
Ingrese el nombre del estudiante 23: w
Ingrese el nombre del estudiante 24: x
Ingrese el nombre del estudiante 25: y
Ingrese el nombre del estudiante 26: z
Ingrese el nombre del estudiante 27: ñ
Ingrese el nombre del estudiante 28: MesiRonaldo

Promedio del curso: 4.56

ESTUDIANTES SOBRE EL PROMEDIO:
b: 4.76
c: 6.08
d: 5.65
e: 5.58
g: 5.86
h: 4.77
i: 4.94
k: 6.97
l: 4.64
o: 5.90
q: 6.99
r: 5.10
y: 6.15
MesiRonaldo: 5.66

ESTUDIANTES BAJO EL PROMEDIO:
a: 4.46
f: 0.96
j: 3.77
m: 3.45
n: 4.34
p: 4.00
s: 2.26
t: 4.04
u: 2.91
v: 4.52
w: 2.94
x: 4.15
z: 4.43
�: 2.36

ESTUDIANTE CON MAYOR PROMEDIO:
q: 6.99

ESTUDIANTE CON MENOR PROMEDIO:
f: 0.96
BUILD SUCCESSFUL (total time: 47 seconds)
 */
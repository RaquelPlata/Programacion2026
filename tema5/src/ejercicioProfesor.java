//un programa que pregumte numero de alumnos de una clase que
// una vez dado el numero de alumnos pregunte el nombre
// y el numero de las materias
//cada alumno nota media y de la clase nota media

import java.util.Scanner;


public class ejercicioProfesor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numAlumnos;
        int numMaterias = 3;
        double sumaMediasClase = 0.0, nota, sumaNotas = 0.0, mediaAlumno, mediaClase;


        System.out.print("Introduce el numero de alumnos: ");
        numAlumnos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print("Introduce el nombre del alumno: ");
            String nombre = sc.nextLine();

            for (int j = 0; j < numMaterias; j++) {
                System.out.print("Introduce la nota de la materia " + (j + 1) + ": ");
                nota = sc.nextDouble();
                sumaNotas += nota;
            }
            sc.nextLine();

            mediaAlumno = sumaNotas / numMaterias;
            sumaMediasClase += mediaAlumno;

            System.out.println("Nota media de " + nombre + ": " + mediaAlumno);
        }
        mediaClase = sumaMediasClase / numAlumnos;
        System.out.println("Nota media de la clase: " + mediaClase);
    }
}
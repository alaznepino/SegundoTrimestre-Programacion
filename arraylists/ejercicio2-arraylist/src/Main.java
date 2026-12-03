//Guarda las notas de los alumnos y alumnas del curso 141GA. Hay
//que guardar las notas por asignatura. Ten en cuenta que no todos los
//alumnos o alumnas están matriculados de todas las asignaturas.
//Cuando tengas todos los datos, muestra la nota media en la asignatura
//de programación y la nota media de cada alumno y alumna.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static String[] asignaturasValidas = {"PROG", "LM", "ED", "BBDD", "ING", "IPE", "DIGI", "SOST"};
    public static ArrayList<String> alumnos = new ArrayList<>();
    public static ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
    public static ArrayList<ArrayList<Integer>> notas = new ArrayList<>();
    // incializarlos dentro de main
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            pedirAlumno();
            asigMatricula();
            asigNotas();
            notaMediaAsig();
            notaMediaAlumn();
        } catch (Exception e) {
            System.out.println("Ha sucedido un error");
        }

    }

    // añade nombres de alumnos
    public static void pedirAlumno() {
        String seguir = null;
        do {
            System.out.println("Añade el nombre del alumno");
            alumnos.add(sc.nextLine());
            System.out.println("Hay más alumnos?");
            seguir = sc.nextLine();
        } while (seguir.equalsIgnoreCase("si"));
    }

    // funcion que dice las asignaturas que tiene cada alumno
    public static void asigMatricula() {
        String respuesta = null;
        for (int i = 0; i < alumnos.size(); i++) {
            asignaturas.add(new ArrayList<>()); // con esto creo nuevas filas para cada alumno
            // hay que comprobar que no esté ya metido
            do {

                System.out.println("En qué asignatura está matriculada/o el alumno " + i);
                String nomAsig = sc.nextLine();
                nomAsig = nomAsig.toUpperCase();

                if (Arrays.asList(asignaturasValidas).contains(nomAsig)) {
                    asignaturas.get(i).add(nomAsig);
                } else {
                    System.out.println("No es una asignatura válida");
                }
                System.out.println("Está matriculada en más asignaturas?");
                respuesta = sc.nextLine();
            } while (respuesta.equalsIgnoreCase("si"));

        }
    }

    public static void asigNotas() {
        //notas.get(notas.size() - 1).add(nota)
        notas.add(new ArrayList<>()); // para añadir filas para cada nota
    }

    public static void notaMediaAsig() {
        //hay que mirar si tiene la asignatura
        //si es asi, suma += notas.get(x).get(posicion)
        System.out.println("La nota media de la asignatura es: ");
    }

    public static void notaMediaAlumn() {
        //recorrer cada fila de alumnos con dos for
        System.out.println("La nota media del alumno es: ");

    }


}
//Guarda las notas de los alumnos y alumnas del curso 141GA. Hay
//que guardar las notas por asignatura. Ten en cuenta que no todos los
//alumnos o alumnas están matriculados de todas las asignaturas.
//Cuando tengas todos los datos, muestra la nota media en la asignatura
//de programación y la nota media de cada alumno y alumna.

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<String> nombres = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[] asignaturasValidas = {"PROG", "LM", "ED", "BBDD", "ING", "IPE", "DIGI", "SOST"};

        try {
            pedirAlumno();
        } catch (Exception e) {
            System.out.println("Ha sucedido un error");
        }

    }

    public static void pedirAlumno() {
        String seguir = null;
        do {
            System.out.println("Añade el nombre del alumno");
            nombres.add(sc.nextLine());
            System.out.println("Quieres seguir?");
            seguir = sc.nextLine();
        } while (seguir.equalsIgnoreCase("si"));
    }


}
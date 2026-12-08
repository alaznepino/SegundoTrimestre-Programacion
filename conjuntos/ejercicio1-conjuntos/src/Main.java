import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

//Crear conjuntos para guardar los datos (nombre) de los jugadores
//que hay disponibles en el mercado de invierno. Se desea agruparlos
//según roles (porteros, defensas, delanteros y centrocampistas).
//En cada conjunto se quieren llevar a cabo altas, bajas y modificaciones.

public class Main {
    public static Scanner sc;
    public static Set<String> porteros;
    public static Set<String> defensas;
    public static Set<String> delanteros;
    public static Set<String> centrocampistas;

    public static void main(String[] args) {

        porteros = new HashSet<>();
        defensas = new HashSet<>();
        delanteros = new HashSet<>();
        centrocampistas = new HashSet<>();
        sc = new Scanner(System.in);

        menu();
    }

    public static void menu() {
        int num = 0;
        do {
            System.out.println("Qué conjunto quieres modificar? " +
                    "1. Porteros" +
                    "2. Defensas" +
                    "3. Centrocampistas" +
                    "4. Delanteros" +
                    "5. Salir");

            num = sc.nextInt();
            sc.nextLine();

            System.out.println("Qué quieres hacer con este grupo?" +
                    "1. Dar de alta" +
                    "2. Dar de baja" +
                    "3. Modificar" +
                    "4. Ver jugadores"
            );

            int num2 = sc.nextInt();
            sc.nextLine();

            switch (num2){
                case 1 -> darAlta();
                case 2 -> darBaja();
                case 3 -> modificar();
                case 4 -> mostrar();
            }

        } while (num != 5);
    }
    public static void darAlta(){

    }

    public static void darBaja(){

    }

    public static void modificar(){

    }

    public static void mostrar(){}

}
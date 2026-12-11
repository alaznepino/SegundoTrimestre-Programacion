import com.sun.source.tree.Tree;

import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

// Guarda en contactos el nombre y el número de teléfono (map) de
//los compañeros de clase. Luego muestra un menú con las siguientes
//opciones:
//1.- Añadir un nuevo número.
//2.- Borrar un número.
//3.- Buscar un número.
//4.- Borrar por nombre.
//5.- Buscar por nombre.
//6.- Salir.
public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Map<Integer, String> agenda;

    public static void main(String[] args) {
        agenda = new TreeMap<>();
        agenda.put(651, "Ibon");
        agenda.put(626, "Ainhoa");
        agenda.put(679, "Txema");

        try {
            menu();
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }
    }

    public static void menu() {
        int numero;
        do {
            System.out.println("""
                    Escoge una opción:\s
                    1.- Añadir un nuevo número.
                    2.- Borrar un número.
                    3.- Buscar un número.
                    4.- Borrar por nombre.
                    5.- Buscar por nombre.
                    6.- Mostrar todos los contactos.
                    7.- Salir.""");

            numero = sc.nextInt();

            switch (numero) {
                case 1 -> anadirNum();
                case 2 -> borrarNum();
                case 3 -> buscarNum();
                case 4 -> borrarNombre();
                case 5 -> buscarNombre();
                case 6 -> mostrarAgenda();
                case 7 -> System.out.println("Finalizando el programa");
                default -> System.out.println("No has escogido una opción válida");
            }
        } while (numero != 7);
    }

    public static void anadirNum() {
        int numero = 0;
        String nombre = "";
        try {
            System.out.println("Dime el número de la persona");
            numero = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("No has añadido un número válido.");
        }
        try {
            System.out.println("Dime el nombre de la persona");
            nombre = sc.nextLine();
        } catch (Exception e) {
            System.out.println("No has añadido un nombre válido.");
        }

        agenda.put(numero, nombre);

    }

    public static void borrarNum() {
        System.out.println("Qué número quieres borrar?");
        int numBorrar = sc.nextInt();

        if (agenda.containsKey(numBorrar)) {
            System.out.println("Se ha borrado " + agenda.remove(numBorrar));

        } else {
            System.out.println("No tienes ese número agendado");
        }
    }

    public static void buscarNum() {
        System.out.println("Qué número quieres buscar?");
        int numBuscar = sc.nextInt();

        if (agenda.containsKey(numBuscar)) {
            System.out.println("Clave: " + numBuscar + " -> Valor: " + agenda.get(numBuscar));
        } else {
            System.out.println("No tienes ese número agendado");
        }
    }

    public static void borrarNombre() {
        System.out.println("Qué nombre quieres borrar?");
        String nombreBorrar = sc.nextLine();

        if () { //recorrer el mapa para encontrar el nombre

        }
    }

    public static void buscarNombre() {
        System.out.println("Qué nombre quieres buscar?");
        String nombreBuscar = sc.nextLine();
        
    }

    public static void mostrarAgenda() {
        Iterator<Integer> it = agenda.keySet().iterator();
        while (it.hasNext()) {
            Integer key = it.next();
            System.out.println("Clave: " + key + " -> Valor: " + agenda.get(key));
        }

    }
}
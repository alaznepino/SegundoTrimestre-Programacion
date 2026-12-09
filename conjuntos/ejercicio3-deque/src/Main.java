import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

//Crea un programa en Java que permita gestionar una pila de libros en
//una biblioteca utilizando la clase Deque. El programa debe ofrecer un
//menú con las siguientes opciones:
//a) Añadir un libro a la pila: Solicitar al usuario el título del libro y colocarlo en la parte superior de la pila.
//b) Consultar el libro en la parte superior: Mostrar el título del libro que está en la parte superior sin eliminarlo.
//c) Retirar el libro en la parte superior: Eliminar el libro de la parte superior de la pila y mostrar su título.
//d) Mostrar todos los libros en la pila: Listar todos los libros, desde el más reciente hasta el más antiguo.
//e) Verificar si la pila está vacía: Informar al usuario si no hay libros en la pila.
//f) Salir del programa.
public class Main {
    public static Deque<String> pilaLibros;
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        pilaLibros = new ArrayDeque<>();
        try {
            menu();
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }
    }
    public static void menu(){

        try {
            System.out.println("Escoge una opción:" +
                    "a) Añadir un libro a la pila.\n" +
                    "b) Consultar el libro en la parte superior.\n" +
                    "c) Retirar el libro en la parte superior.\n" +
                    "d) Mostrar todos los libros en la pila.\n" +
                    "e) Verificar si la pila está vacía.\n" +
                    "f) Salir del programa.");

            char letra = sc.next().charAt(0);

            switch (letra){
                case 'a' -> anadirLibro();
                case 'b' -> consultarLibro();
                case 'c' -> retirarLibro();
                case 'd' -> mostrarLibros();
                case 'e' -> verificarEmpty();
                case 'f' -> System.out.println("Finalizando el programa...");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

    public static void anadirLibro(){

    }

    public static void consultarLibro(){

    }

    public static void retirarLibro(){

    }

    public static void mostrarLibros(){

    }

    public static void verificarEmpty(){

    }


}
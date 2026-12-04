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
    public static void main(String[] args) {
        menu();
    }
    public static void menu(){
        System.out.println("Escoge una opción:" +
                "a) Añadir un libro a la pila.\n" +
                "b) Consultar el libro en la parte superior.\n" +
                "c) Retirar el libro en la parte superior.\n" +
                "d) Mostrar todos los libros en la pila.\n" +
                "e) Verificar si la pila está vacía.\n" +
                "f) Salir del programa.");
    }
}
// 1. Crea un arraylist para guardar valores de tipo real (Float o Double)
//que iremos introduciendo por teclado hasta finalizar (mientras quiera continuar). Posteriormente
// muestra un menu para que el usuario pueda realizar las siguientes operaciones:
//a) Visualizar el valor máximo y el mínimo.
//b) Solicitar un número y buscarlo. Muestra un mensaje indicando
//si lo has encontrado o no.
//c) Solicitar un número, buscarlo y borrarlo. Si no se encuentra muestra un mensaje de error.
//d) Convertir el arrayList en un array.
//e) Si no está vacío, mostrar el número de elementos que contiene.
//f) Insertar un nuevo elemento por el final.
//g) Insertar un nuevo elemento en la posición que te indique el usuario.
//h) Borrar un elemento de una posición concreta.
//i) Calcular la suma y la media aritmética de los valores contenidos.
//j) Finalizar.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static ArrayList<Double> miLista = new ArrayList<>();
    public static boolean error;

    public static void main(String[] args) {
        try {
            rellenarArray();
            menu();
        } catch (Exception e) {
            System.out.println("Error: algo ha sucedido mal");
        }
    }

    public static void rellenarArray() {
        String respuesta;
        int i = 0;
        do {
            double numero = 0;
            System.out.println("Agrega el número " + (i + 1));
            numero = agregarNum();
            miLista.add(numero);
            i++;
            sc.nextLine();
            System.out.println("Quieres seguir?");
            respuesta = sc.nextLine();
        } while (respuesta.equalsIgnoreCase("si"));
        System.out.println(miLista);
    }

    public static double agregarNum() {
        double numero = 0;
        do {
            error = true;
            try {
                numero = sc.nextDouble();
                error = false;
            } catch (InputMismatchException e) {
                System.out.println("No has añadido un numero, vuelve a intentarlo");
                sc.nextLine();
            }
        } while (error);
        return numero;
    }

    public static void menu() {
        char letra = 0;
        do {
            try {
                System.out.println("""
                        Qué quieres hacer?\s
                        a) Visualizar el valor máximo y el mínimo.
                        b) Solicitar un numero y buscarlo. Muestra un mensaje indicando si lo has encontrado o no.
                        c) Solicitar un numero, buscarlo y borrarlo. Sino se encuentra muestra un mensaje de error.
                        d) Convertir el arrayList en un array.
                        e) Si no esta vacío, mostrar el numero de elementos que contiene.
                        f) Insertar un nuevo elemento por el final.
                        g) Insertar un nuevo elemento en la posición que te indique el usuario.
                        h) Borrar un elemento de una posición concreta.
                        i) Calcular la suma y la media aritmética de los valores contenidos.
                        j) Finalizar.\s
                        Escoge una letra:\s""");

                letra = sc.nextLine().charAt(0);

                switch (letra) {
                    case 'a' -> valorMaxMin();
                    case 'b' -> buscaNumero();
                    case 'c' -> borraNumero();
                    case 'd' -> convertirArray();
                    case 'e' -> numElementos();
                    case 'f' -> addFinal();
                    case 'g' -> addPosicion();
                    case 'h' -> borraElem();
                    case 'i' -> sumaMedia();
                    case 'j' -> System.out.println("Finalizando el proyecto...");
                    default -> System.out.println("Error: no existe esa opción");
                }
            } catch (Exception e) {
                System.out.println("Ha sucedido un error");
            }
        } while (letra != 'j');
    }

    // otra opcion: collections.max(miLista)/min
    // ordenarlo con Comparator.naturalOrder y coger el primero y último
    public static void valorMaxMin() {
        double valorMax = miLista.getFirst();
        double valorMin = miLista.getFirst();
        for (int i = 0; i < miLista.size(); i++) {
            if (valorMax < miLista.get(i)) {
                valorMax = miLista.get(i);
            } else if (valorMin > miLista.get(i)) {
                valorMin = miLista.get(i);
            }
        }
        System.out.println("El número mayor es " + valorMax + " y el menor " + valorMin);
    }

    public static void buscaNumero() {
        double numBusca = 0;
        do {
            error = true;
            try {
                System.out.println("Qué numero quieres buscar?"); //puedo añadir esto a la funcion de pedir numero
                numBusca = sc.nextDouble();
                sc.nextLine();
                error = false;
            } catch (Exception e) {
                System.out.println("Error: no has añadido un número");
                sc.next();
            }
        } while (error);

        if (miLista.contains(numBusca)) {
            System.out.println("Se ha encontrado el número");
        } else {
            System.out.println("No se ha encontrado el número");
        }
    }

    public static void borraNumero() {
        double numBorra = 0;
        do {
            error = true;
            try {
                System.out.println("Qué numero quieres borrar?");
                numBorra = sc.nextDouble();
                sc.nextLine();
                error = false;
            } catch (Exception e) {
                System.out.println("Error: no has añadido un tipo de dato válido");
                sc.next();
            }
        } while (error);

        if (miLista.contains(numBorra)) {
            miLista.remove(numBorra);
        } else {
            System.out.println("No se ha encontrado el número");
        }
        System.out.println(miLista);
    }

    public static void convertirArray() {
        Double[] listaArray = miLista.toArray(new Double[0]);
        System.out.println(Arrays.toString(listaArray));
    }

    public static void numElementos() {
        // si la lista está vacia (miLista.isEmpty())...
        System.out.println(miLista.size());
    }

    public static void addFinal() {
        double addNum = pedirNum();

        miLista.add(addNum);
        System.out.println(miLista);
        sc.nextLine();
    }

    public static void addPosicion() {
        double addNumPos = pedirNum();

        System.out.println("En qué posición?");
        int posicion = sc.nextInt();
        sc.nextLine();

        miLista.add(posicion, addNumPos);
        System.out.println(miLista);
    }

    public static double pedirNum() {
        double addNum = 0;
        do {
            error = true;
            try {
                System.out.println("Dime el número que quieras añadir");
                addNum = sc.nextDouble();
                error = false;
            } catch (Exception e) {
                System.out.println("No has añadido un tipo de dato correcto");
                sc.next();
            }
        } while (error);
        return addNum;
    }

    public static void borraElem() {
        System.out.println("Qué posición quieres borrar?");
        int borrPosicion = sc.nextInt();
        sc.nextLine();

        miLista.remove(borrPosicion);
        System.out.println(miLista);
    }

    public static void sumaMedia() {
        double suma = 0;
        for (int i = 0; i < miLista.size(); i++) {
            suma += miLista.get(i);
        }
        double media = suma / miLista.size();
        System.out.println("La suma es " + suma + " y la media es " + media);
    }
}

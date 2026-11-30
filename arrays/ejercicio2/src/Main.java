//Crea un array para almacenar numeros enteros generados aleatoria- ´
//mente. El número de números a generar, lo solicitaremos como dato ´
//de entrada. Muestra por pantalla el valor de cada posicion y la suma ´
//de todos los valores.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] listaNumeros = new int[cantidad()];

        try {
            valorPosi(listaNumeros);
            suma(listaNumeros);
        } catch (Exception e) {
            System.out.println("Algo ha sucedido mal");
        }
    }

    public static int cantidad() {
        Scanner sc = new Scanner(System.in);
        boolean error;
        int tamanio = 0;
        do {
            error = true;
            try {
                System.out.println("Cuál es el tamaño del array?");
                tamanio = sc.nextInt();
                error = false;
            } catch (Exception e) {
                System.out.println("No has añadido un número válido.");
            }
        } while (error);
        return tamanio;
    }

    public static void valorPosi(int[] listaNumeros) {
        for (int i = 0; i < listaNumeros.length; i++) {
            listaNumeros[i] = (int) (Math.random() * 100);
            System.out.println(listaNumeros[i]);
        }
    }

    public static void suma(int[] listaNumeros) {
        int suma = 0;
        for (int listaNumero : listaNumeros) {
            suma = suma + listaNumero;
        }

        System.out.println("La suma es: " + suma);
    }
}
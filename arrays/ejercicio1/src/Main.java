// Crear un array de 10 elementos para guardar en él valores de tipo real
//(float o double) que iremos introduciendo por teclado. Posteriormente,
//visualizar el valor máximo y el mínimo.

import java.util.Scanner;

public class Main {
    public static double[] listaNumeros = new double[10];

    public static void main(String[] args) {
        try {
            llenarArray();
            mayorMenor();
        } catch (Exception e) {
            System.out.println("Ha sucedido un error");
        }
    }

    public static void llenarArray() {
        Scanner sc = new Scanner(System.in);
        for (int x = 0; x < listaNumeros.length; x++) {
            System.out.println("Introduce el número " + x);
            listaNumeros[x] = sc.nextInt();
        }
    }

    public static void mayorMenor() {
        double numMayor = listaNumeros[0];
        double numMenor = listaNumeros[0];

        for (double listaNumero : listaNumeros) {
            if (listaNumero > numMayor) {
                numMayor = listaNumero;
            } else if(listaNumero < numMenor) {
                numMenor = listaNumero;
            }
        }
        System.out.println("El numero mayor es: " + numMayor);
        System.out.println("El numero menor es: " + numMenor);
    }
}
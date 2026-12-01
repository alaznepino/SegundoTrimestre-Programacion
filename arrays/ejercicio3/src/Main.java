//Crea un array de caracteres que contenga las letras de la 'A' a la 'Z'
//(mayúsculas). Después, ve pidiendo posiciones del array por teclado
//y si la posición es correcta, se añadirá el carácter a una cadena que se
//mostrara al final, se dejará de insertar cuando se introduzca un -1.
//        Por ejemplo, si escribo los siguientes números
//        0 //Añadirá la 'A'
//        5 //Añadirá la 'F'
//        25 //Añadirá la 'Z'
//        50 //Error, inserte otro número
//        -1 //fin
//Cadena resultante: AFZ

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static char[] abecedario = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static StringBuilder cadena = new StringBuilder();
    public static void main(String[] args) {
        anadirLetra();
    }

    public static void anadirLetra() {
        int posicion = pedirPosic();
        while (posicion != -1) {
            if (posicion > abecedario.length || posicion < 0) { // arrayindexoutofbounds
                System.out.println("Error, inserte otro número");
            } else {
                cadena.append(abecedario[posicion]);
            }
            System.out.println("Dime otra posición, si quieres terminar pon -1");
            posicion = sc.nextInt();
        }
        System.out.println("Cadena resultante: " + cadena);
    }

    public static int pedirPosic() {
        int posicion = 0;
        try {
            System.out.println("Dime una posición");
            posicion = sc.nextInt();
        } catch (Exception e) {
            System.out.println("No has añadido un tipo de dato válido");
        }
        return posicion;
    }
}
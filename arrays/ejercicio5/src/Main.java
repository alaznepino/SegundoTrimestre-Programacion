import java.util.Arrays;
import java.util.Scanner;

//Realiza un programa que cuente el número de veces que aparece cada
//una de las letras de un texto introducido por el teclado y a continuación
//visualice el resultado
public class Main {
    public static StringBuilder resultado = new StringBuilder();
    public static char[] abecedario = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'ñ', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    public static int[] contadorArray;

    public static void main(String[] args) {
        contadorArray = new int[abecedario.length];

        try {
            pedirTexto();
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }

    }

    public static void pedirTexto(){
        Scanner sc = new Scanner(System.in);
        String texto = "";
        try {
            System.out.println("Proporciona un texto");
            texto = sc.nextLine().toLowerCase();
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }

        contaLetras(texto);
    }

    public static void contaLetras(String texto){
        for (int i = 0; i < abecedario.length; i++) {
            int contador = 0;
            for (int j = 0; j < texto.length(); j++) {
                if (abecedario[i] == texto.charAt(j)) {
                    contador = contador + 1; //guardar los datos en otro array
                }
            }
            contadorArray[i] = contador;
            if (contador != 0) {
                resultado.append("Letra ").append(abecedario[i]).append(" aparece ").append(contador).append(" veces.\n");
            }
        }
        System.out.println(resultado);
        System.out.println(Arrays.toString(contadorArray));
    }
}
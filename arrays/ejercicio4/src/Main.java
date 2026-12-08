import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

//Desarrolla un programa que solicite al usuario un mes en letra y
// que compruebe que es correcto.
public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String[] meses ={"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};

        System.out.println(existeMes(meses)); //un if para escribir si es correcto o no
    }

    public static boolean existeMes(String[] meses){
        String tecleaMes = null;
        try {
            System.out.println("Dime un mes");
            tecleaMes = sc.nextLine().toLowerCase(Locale.ROOT);
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }

        return Arrays.asList(meses).contains(tecleaMes);
    }
}
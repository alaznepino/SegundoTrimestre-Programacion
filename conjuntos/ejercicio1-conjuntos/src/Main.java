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
            System.out.println("Qué conjunto quieres modificar?\n" +
                    "1. Porteros\n" +
                    "2. Defensas\n" +
                    "3. Centrocampistas\n" +
                    "4. Delanteros\n" +
                    "5. Salir");

            num = sc.nextInt();
            sc.nextLine();

            if (num >= 1 && num <= 4) {
                Set<String> grupoElegido = null;

                switch (num) {
                    case 1 -> grupoElegido = porteros;
                    case 2 -> grupoElegido = defensas;
                    case 3 -> grupoElegido = centrocampistas;
                    case 4 -> grupoElegido = delanteros;
                }

                System.out.println("Qué quieres hacer con este grupo?\n" +
                        "1. Dar de alta\n" +
                        "2. Dar de baja\n" +
                        "3. Modificar\n" +
                        "4. Ver jugadores"
                );

                int num2 = sc.nextInt();
                sc.nextLine();

                switch (num2) {
                    case 1 -> darAlta(grupoElegido);
                    case 2 -> darBaja(grupoElegido);
                    case 3 -> modificar(grupoElegido);
                    case 4 -> mostrar(grupoElegido);
                    default -> System.out.println("Opción no válida.");
                }
            } else if (num != 5) {
                System.out.println("Opción no válida.");
            } else {
                System.out.println("Fin del programa.");
            }
        } while (num != 5);
    }


    public static void darAlta(Set<String> grupoElegido){
        System.out.println("Dime el nombre de la persona que quieres añadir");
        String nombre = sc.nextLine();
        if(grupoElegido.add(nombre)){
            System.out.println("Se ha añadido el nombre");
        } else{
            System.out.println("Es un nombre repetido");
        }

    }

    public static void darBaja(Set<String> grupoElegido){
        System.out.println("Dime el nombre de la persona que quieres borrar");
        String nombre = sc.nextLine();
        if(grupoElegido.remove(nombre)){
            System.out.println("Se ha borrado el nombre");
        } else{
            System.out.println("No existe este nombre");
        }
    }

    public static void modificar(Set<String> grupoElegido){
        System.out.print("Nombre actual del jugador: ");
        String nombreViejo = sc.nextLine();

        if (!grupoElegido.contains(nombreViejo)) {
            System.out.println("Ese jugador no está en este grupo.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        String nombreNuevo = sc.nextLine();

        if (grupoElegido.add(nombreNuevo)) {
            grupoElegido.remove(nombreViejo);
            System.out.println("Nombre modificado correctamente.");
        } else {
            System.out.println("No se puede cambiar: ya existe otro jugador con ese nombre.");
        }
    }

    public static void mostrar(Set<String> grupoElegido){
       if(grupoElegido.isEmpty()){
           System.out.println("Está vacío");
       } else{
           System.out.println(grupoElegido);
       }

    }

}
import java.text.Format;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

//Crea una cola en la que guardar la fecha de caducidad de unos productos y en otra coincidente guarda el nombre
//de los productos. Posteriormente, solicita una fecha y elimina de las colas los productos caducados.
public class Main {
    public static Queue<LocalDate> listaFechas;
    public static Queue<String> listaProd;
    public static Scanner sc;
    public static boolean error;

    public static void main(String[] args) {
        sc = new Scanner(System.in);
        listaFechas = new LinkedList<>();
        listaProd = new LinkedList<>();

        try {
            rellenarProd();

            System.out.println("Todos los productos");
            System.out.println(listaFechas);
            System.out.println(listaProd);

            prodCaducados();

            System.out.println("Lista con los productos caducados eliminados");
            System.out.println(listaFechas);
            System.out.println(listaProd);
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }
    }

    public static void rellenarProd() {
        String respuesta;
        do {
            listaFechas.add(pedirFecha());
            listaProd.add(pedirNombre());
            System.out.println("Hay más productos?");
            respuesta = sc.nextLine();
        } while (respuesta.contentEquals("si"));
    }

    public static LocalDate pedirFecha() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String entrada = null;;
        LocalDate fechaProd = null;

        do {
            error = true;
            try {
                System.out.println("Dime la fecha de caducidad del producto");
                entrada = sc.nextLine();
                fechaProd = LocalDate.parse(entrada, formato);
                error = false;
            } catch (Exception e) {
                System.out.println("No has añadido una fecha correcta");
            }
        } while(error);

        return fechaProd;
    }

    public static String pedirNombre() {
        System.out.println("Dime el nombre del producto"); // queda validar nombre
        return sc.nextLine();
    }

    public static void prodCaducados() throws Exception{
        LocalDate fechaComprobar = LocalDate.now();
        int tamaño = listaFechas.size();

        for (int i = 0; i < tamaño; i++) {
            LocalDate fechaProducto = listaFechas.poll();
            String nombreProducto = listaProd.poll();

            if (fechaProducto.isAfter(fechaComprobar)) {
                listaFechas.add(fechaProducto);
                listaProd.add(nombreProducto);
            }
        }
    }

}
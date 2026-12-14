//Un refugio de animales necesita un programa que les permita gestionar su inventario de animales.
//Los datos se manejarán con diferentes estructuras: un array para especies comunes que aceptan,
//un ArrayList para registrar animales rescatados, un Map para asociar cada
//animal con su cuidador o cuidadora y una cola para entregar a los animales en adopción.
//Especies que el refugio acepta: perro, gato, conejo, loro y tortuga.
//Animales rescatados (ArrayList): cada elemento será una cadena con
//el nombre del animal y su especie (por ejemplo, Luna - Perro). Esta
//lista debe permitir agregar y eliminar animales según sean admitidos
//o llevados a la cola de adopción.
//Relación cuidador-animal. Map para almacenar la relación entre el
//nombre de un animal (clave) y el nombre de su cuidador asignado
//(valor). Por ejemplo:
//Clave: Luna Valor: María
//Cuando los animales son rescatados y están bien, pasan de la lista de
//animales rescatados a la cola de animales en espera de adopción.
//Implementa un menu para realizar las siguientes operaciones:
//a) Ver especies aceptadas.
//b) Agregar un nuevo animal al listado de rescatados.
//c) Asignar un cuidador a un animal.
//d) Pasar un animal a la cola de espera de adopción.
//e) Adoptar un animal.
//f) Lista todos los animales y sus cuidadores actuales.
//g) Salir

public static Scanner sc = new Scanner(System.in);
public static String[] arrayEspecies = {"perro", "gato", "conejo", "loro", "tortuga"};
public static ArrayList<String> alAnimalesRescatados;
public static HashMap<String, String> mapAnimalCuidador;
public static Queue<String> colaAdopcion;

void main() {
    try {
        alAnimalesRescatados = new ArrayList<>();
        mapAnimalCuidador = new HashMap<>();
        colaAdopcion = new LinkedList<>();
        menu();
    } catch (Exception e) {
        System.out.println("Ha ocurrido un error");
    }
}

public static void menu() {
    char letra;
    do {
        System.out.println("""
                Escoge una opción:\s
                a) Ver especies aceptadas.
                b) Agregar un nuevo animal al listado de rescatados.
                c) Asignar un cuidador a un animal.
                d) Pasar un animal a la cola de espera de adopción.
                e) Adoptar un animal.
                f) Lista todos los animales y sus cuidadores actuales.
                g) Salir""");

        letra = sc.next().charAt(0);
        sc.nextLine();

        switch (letra) {
            case 'a' -> especiesAceptadas();
            case 'b' -> agregarAnimal();
            case 'c' -> asignarCuidador();
            case 'd' -> animalColaEspera();
            case 'e' -> adoptarAnimal();
            case 'f' -> registro();
            case 'g' -> System.out.println("Finalizando el programa...");
            default -> System.out.println("No has escogido una opción válida");
        }
    } while (letra != 'g');
}

public static void especiesAceptadas() {
    System.out.println("Las especies permitidas son:");
    for (int i = 0; i < arrayEspecies.length; i++) {
        System.out.println("La especie " + (i + 1) + " es: " + arrayEspecies[i]);
    }
    // array a list para mostrarlo con .toString
}

public static void agregarAnimal() {
    System.out.println("Dime el nombre del animal"); //hay que asegurarse de que no está repetido
    String nomAnimal = sc.nextLine();
    System.out.println("Dime la especie del animal");
    String especie = sc.nextLine();

    for (int i = 0; i < arrayEspecies.length; i++) {
        if (arrayEspecies[i].equalsIgnoreCase(especie)) {
            alAnimalesRescatados.add(nomAnimal + " - " + especie);
        }
    }

    System.out.println(alAnimalesRescatados);
}

public static void asignarCuidador() {
    boolean encontrado = false;
    System.out.println("A qué animal quieres asignar cuidador?");
    String nombreAnimal = sc.nextLine();

    do {
        for (String alAnimalesRescatado : alAnimalesRescatados) {
            if (alAnimalesRescatado.startsWith(nombreAnimal)) {
                encontrado = true;
                System.out.println("Dime el nombre del cuidador");
                String nombreCuidador = sc.nextLine();
                mapAnimalCuidador.put(nombreAnimal, nombreCuidador);
            } else {
                System.out.println("Ese animal no está registrado");
            }
        }
    } while (!encontrado);
    System.out.println(mapAnimalCuidador);
}

public static void animalColaEspera() {
    System.out.println("Qué animal está listo?");
    String animalListo = sc.nextLine();
    for (String alAnimalesRescatado : alAnimalesRescatados) {
        if (alAnimalesRescatado.startsWith(animalListo)) {
            colaAdopcion.add(animalListo);
            alAnimalesRescatados.remove(animalListo);
        } else{
            System.out.println("Ese animal no está disponible");
        }
    }

    System.out.println(colaAdopcion);
}


public static void adoptarAnimal() {
    if(colaAdopcion.isEmpty()){
        System.out.println("No hay animales en la cola");
    } else{
        String animalAdoptado = colaAdopcion.poll();
        mapAnimalCuidador.remove(animalAdoptado);
        System.out.println("Felicidades " + animalAdoptado + " acaba de ser adoptado!");
    }
}

public static void registro() {
    System.out.println(mapAnimalCuidador);
}
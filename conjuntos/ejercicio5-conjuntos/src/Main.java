//Un refugio de animales necesita un programa que les permita gestionar su inventario de animales.
//Los datos se manejarán con diferentes estructuras: un array para especies comunes que aceptan,
//un ArrayList para registrar animales rescatados, un Map para asociar cada
//animal con su cuidador o cuidadora y una cola para entregar a los
//animales en adopción.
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

void main() {
    menu();
}

public static void menu(){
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

        switch (letra){
            case 'a' -> especiesAceptadas();
            case 'b' -> agregarAnimal();
            case 'c' -> asignarCuidador();
            case 'd' -> animalColaEspera();
            case 'e' -> adoptarAnimal();
            case 'f' -> registro();
            case 'g' -> System.out.println("Finalizando el programa...");
            default -> System.out.println("No has escogido una opción válida");
        }
    } while(letra != 'g');
}

public static void especiesAceptadas(){
    String[] arrayEspecies = {"Perro", "Gato", "Conejo", "Loro", "Tortuga"};
    System.out.println("Las especies permitidas son:");
    for (int i = 0; i < arrayEspecies.length; i++) {
        System.out.println("La especie " + i + " es: " + arrayEspecies[i]);
    }
}

public static void agregarAnimal(){

}

public static void asignarCuidador(){

}

public static void animalColaEspera(){

}

public static void adoptarAnimal(){

}

public static void registro(){

}
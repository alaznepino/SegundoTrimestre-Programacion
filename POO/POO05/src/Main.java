//Modela una biblioteca universitaria. La biblioteca contiene varios libros y cada libro tiene un autor. De cada libro se tienen tres ejemplares.
//Los alumnos pueden alquilar/devolver libros pero nunca mas de dos. ´
//Pasos a seguir para realizar el ejercicio:
//a) Codifica las clases y sus relaciones. Cada clase tiene que tener un
//mínimo de tres atributos (Titulo, editorial, numero de p ´ aginas,..., ´
//Nombre del autor, fecha de nacimiento, pa´ıs de nacimiento,....
//Nombre del alumno, dni, fecha de nacimiento, pa´ıs de nacimiento,....)
//b) Genera una serie de libros, autores y alumnos.
//c) Muestra un menu que permita a un alumno alquilar, devolver
//un libro o mostrar todos los datos (libros con autores y alumnos
//con libros)

public static Scanner sc;
void main() {

    sc = new Scanner(System.in);

    crearLibros();
    crearAutores();
    crearAlumnos();
    menu();

}

public static void crearLibros() {
    // libros ya creados
    Libro l1 = new Libro("Libro uno", "Editorial uno", 200, 3);
    Libro l2 = new Libro("Libro dos", "Editorial uno", 200, 3);
}

public static void crearAutores(){

}
public static void crearAlumnos(){

}

public static void menu(){
    System.out.println("---- MENÚ BIBLIOTECA ----" +
            "1. Alquilar libro" +
            "2. Devolver libro" +
            "3. Ver datos disponibles" +
            "4. Salir");

    int num = sc.nextInt();

    switch(num){
        case 1 -> alquilarLibro();
        case 2 -> devolverLibro();
        case 3 ->verDatos();
        case 4 -> System.out.println("Finalizando el programa...");
    }
}

public static void alquilarLibro(){

}

public static void devolverLibro(){

}

public static void verDatos(){

}
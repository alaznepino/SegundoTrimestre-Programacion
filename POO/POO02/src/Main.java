//Crea una agenda con los datos de los alumnos de clase. De cada
//alumno guarda su código, nombre, domicilio y teléfono. Una vez
//introducido sus datos, se visualizarán los datos del alumno que corresponda
//con un código tecleado.
public static ArrayList<Alumno> agenda;
public static Scanner sc = new Scanner(System.in);
public static boolean error;


//Otra opcion:
//public static Map<Integer, Alumno> mapAgenda = new Map<Integer, Alumno>() {
//Y buscar al alumno por el código guardado en Integer.

void main() {

    agenda = new ArrayList<>();

    // Alumnos pre creados
    Alumno a1 = new Alumno();
    a1.setCodigo(555);
    a1.setDomicilio("Calle uwu");
    a1.setNombre("Alas");
    a1.setTelefono(688);

    Alumno a2 = new Alumno();
    a2.setCodigo(455);
    a2.setDomicilio("Calle omg");
    a2.setNombre("Ibonx");
    a2.setTelefono(651);

    agenda.add(a1);
    agenda.add(a2);

    System.out.println(agenda);

    try {
        anadirAlumno();
        encontrarAlumno();
    } catch (Exception e) {
        System.out.println("Ha ocurrido un error");
    }
}

public static void anadirAlumno() {
    Alumno a = new Alumno();
    try {
        codigoAlumno(a);
        domicilioAlumno(a);
        nombreAlumno(a);
        telefonoAlumno(a);
    } catch (Exception e) {
        System.out.println("Algo ha sucedido mal");
    }
    agenda.add(a);
}

public static void codigoAlumno(Alumno a) {
    do {
        error = true;
        try {
            System.out.println("Dime su código (De 100 a 999)"); // aquí va el bucle de la validación
            a.setCodigo(sc.nextInt());
            sc.nextLine();
            error = false;
        } catch (Exception e) {
            System.out.println("No has añadido un código correcto, vuelve a intentarlo");
            sc.nextLine();
        }
    } while (error);
}

public static void domicilioAlumno(Alumno a) {
    do {
        try {
            System.out.println("Dime su domicilio");
            a.setDomicilio(sc.nextLine());
        } catch (Exception e) {
            System.out.println("No has añadido una dirección válida");
        }
    } while (error);
}

private static void nombreAlumno(Alumno a) {
    do {
        error = true;
        try {
            System.out.println("Dime su nombre");
            a.setNombre(sc.nextLine());
            error = false;
        } catch (Exception e) {
            System.out.println("No has añadido ");
        }
    } while(error);
}

public static void telefonoAlumno(Alumno a){
    do {
        error = true;
        try {
            System.out.println("Dime su teléfono");
            a.setTelefono(sc.nextInt());
            error = false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    } while(error);
}

public static void encontrarAlumno() {
    System.out.println("Teclea el código del alumno que quieres visualizar");
    int code = sc.nextInt();

    for (Alumno actual : agenda) {
        if (actual.getCodigo() == code) {
            System.out.println(actual);
        }
    }
}



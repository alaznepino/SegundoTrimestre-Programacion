//Crea una agenda con los datos de los alumnos de clase. De cada
//alumno guarda su código, nombre, domicilio y teléfono. Una vez
//introducido sus datos, se visualizarán los datos del alumno que corresponda
//con un código tecleado.
public static ArrayList<Alumno> agenda = new ArrayList<>();
public static Scanner sc = new Scanner(System.in);

void main() {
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

    anadirAlumno();
    encontrarAlumno();
}

public static void anadirAlumno() {
    Alumno a = new Alumno();
    System.out.println("Dime su código");
    a.setCodigo(sc.nextInt());
    sc.nextLine();
    System.out.println("Dime su domicilio");
    a.setDomicilio(sc.nextLine());
    System.out.println("Dime su nombre");
    a.setNombre(sc.nextLine());
    System.out.println("Dime su teléfono");
    a.setTelefono(sc.nextInt());

    agenda.add(a);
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

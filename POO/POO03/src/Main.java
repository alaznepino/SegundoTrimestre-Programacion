//Define una clase Persona con los siguientes datos: nombre, dNacimiento (día de nacimiento),
// mNacimiento (mes de nacimiento), aNacimiento (año de nacimiento), dirección, código postal y ciudad. ´
//Crea varios objetos de tipo Persona y a traves de un programa muestra los siguientes datos:
//Nombre de la persona de mayor edad.
//Nombre de las personas que viven en Elche.
//Número de personas mayores de edad.
//Hay que comprobar que todos los campos contienen información y
//que es lógica.
static ArrayList<Persona> agenda;
void main() {

    agenda = new ArrayList<>();

    Persona p1 = new Persona("Alas", "Vitoria", 1009, "Achótegui", 2003, 9, 11);
    Persona p2 = new Persona("Mario", "Elche", 3201, "Josep Maria Buck", 2007, 10, 30);
    Persona p3 = new Persona("Daniela", "Elche", 3208, "Idunno", 2009, 3, 14);

    agenda.add(p1);
    agenda.add(p2);
    agenda.add(p3);

    mayorEdad();
    ubicacionElche();
    contadorMayorEdad();
}

//public static void mayorEdad(){ // utilizar period para ser mas concretos y no tener que usar if
//    for (int i = 0; i < agenda.size(); i++) {
//        for (int j = 1; j < agenda.size(); j++) {
//            if (getPersona(i).getmNacimiento() > agenda.get(j).getmNacimiento()){
//                Persona mayor = agenda.get(i);
//            } else if (getPersona(i).getmNacimiento() < agenda.get(j).getmNacimiento()) {
//                Persona mayor = agenda.get(j);
//            } else{
//                if()
//            }
//        }
//    }
//}

private static Persona getPersona(int i) {
    return agenda.get(i);
}

public static void ubicacionElche(){
    StringBuilder ilicitanos = new StringBuilder();
    for (Persona actual : agenda) {
        if (Objects.equals(actual.getCiudad(), "Elche")) {
            ilicitanos.append(actual.getNombre()).append("\n");
        }
    }
    System.out.println(ilicitanos);
}

public static void contadorMayorEdad(){
    for (int i = 0; i < agenda.size(); i++) {

    }
}

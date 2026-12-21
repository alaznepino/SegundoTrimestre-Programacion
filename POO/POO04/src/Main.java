//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static ArrayList<Pelicula> listaPeliculas;
static ArrayList<Estudio> listaEstudios;

void main() {
    //separar esto en metodos
    int tel1 = 333333;
    int tel2 = 333334;
    int tel3 = 333335;

    ArrayList<Integer> listaTel = new ArrayList<>();
    listaTel.add(tel1);
    listaTel.add(tel2);
    listaTel.add(tel3);

    Estudio e1 = new Estudio("estudio1", "londres", "uwu", "https...1", LocalDate.of(2003, 9, 11), "uk", listaTel);
    Estudio e2 = new Estudio("estudio2", "madrid", "owo", "https...2", LocalDate.of(2005, 8, 13), "españa", listaTel);
    Estudio e3 = new Estudio("estudio3", "barcelona", "iwi", "https...3", LocalDate.of(1994, 1, 1), "españa", listaTel);


    ArrayList<Estudio> listaEstudios1 = new ArrayList<>();
    listaEstudios1.add(e1);
    listaEstudios1.add(e2);

    ArrayList<Estudio> listaEstudios2 = new ArrayList<>();
    listaEstudios2.add(e1);

    ArrayList<Estudio> listaEstudios3 = new ArrayList<>();
    listaEstudios3.add(e1);
    listaEstudios3.add(e2);
    listaEstudios3.add(e3);


    Pelicula p1 = new Pelicula("peli uno", 2002, 120, "thriller", listaEstudios1);
    Pelicula p2 = new Pelicula("peli dos", 2008, 150, "comedia", listaEstudios2);
    Pelicula p3 = new Pelicula("peli tres", 2015, 186, "romance", listaEstudios3);

    listaPeliculas = new ArrayList<>();
    listaPeliculas.add(p1);
    listaPeliculas.add(p2);
    listaPeliculas.add(p3);

    listaEstudios = new ArrayList<>();
    listaEstudios.add(e1);
    listaEstudios.add(e2);
    listaEstudios.add(e3);

    peliMasLarga();
    mayorNumProducidas();
}

public static void peliMasLarga() {
    Pelicula masLarga;
    masLarga = listaPeliculas.getFirst();
    for (int i = 1; i < listaPeliculas.size(); i++) {
        if (listaPeliculas.get(i).getDuracion() > masLarga.getDuracion()) {
            masLarga = listaPeliculas.get(i);
        }
    }
    System.out.println("La pelicula más larga es: " + masLarga.getTitulo());
    System.out.println("Los estudios que han trabajado en ella son: ");
    for (int i = 0; i < masLarga.getListaEstudios().size(); i++) {
        System.out.println((i+ 1) + ": " + masLarga.getListaEstudios().get(i).getNombre());
    }

}

public static void mayorNumProducidas() {
    // otra forma: un array para guardar los contadores. despues mostrar el coincidente.
    int contadorMax = 0;
    String masEstudio = "";
    for (Estudio listaEstudio : listaEstudios) {
        int contador = 0;
        for (Pelicula listaPelicula : listaPeliculas) {
            if (listaPelicula.getListaEstudios().contains(listaEstudio)) {
                contador++;
                //un booleano para decir que la he encontrado
            }
        }
        if (contador > contadorMax) {
            contadorMax = contador;
            masEstudio = listaEstudio.getNombre();
        }

    }
    System.out.println("El nombre del estudio que más peliculas ha hecho es: " + masEstudio);
}
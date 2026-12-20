//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    int tel1 = 333333;
    int tel2 = 333334;
    int tel3 = 333335;

    ArrayList<Integer> listaTel = new ArrayList<>();
    listaTel.add(tel1);
    listaTel.add(tel2);
    listaTel.add(tel3);

    Estudio e1 = new Estudio("estudio1", "londres", "uwu", "https...1", 11/9/2003, "uk", listaTel);
    Estudio e2 = new Estudio("estudio2", "madrid", "owo", "https...2", 13/8/2005, "españa", listaTel);
    Estudio e3 = new Estudio("estudio3", "barcelona", "iwi", "https...3", 13/1/1994, "españa", listaTel);


    ArrayList<Estudio> listaEstudios1 = new ArrayList<>();
    listaEstudios1.add(e1);
    listaEstudios1.add(e2);

    ArrayList<Estudio> listaEstudios2 = new ArrayList<>();
    listaEstudios1.add(e1);

    ArrayList<Estudio> listaEstudios3 = new ArrayList<>();
    listaEstudios1.add(e1);
    listaEstudios1.add(e2);
    listaEstudios1.add(e3);


    Pelicula p1 = new Pelicula("peli uno", 2002, 120, "thriller", listaEstudios1);
    Pelicula p2 = new Pelicula("peli dos", 2008, 150, "comedia", listaEstudios2);
    Pelicula p3 = new Pelicula("peli tres", 2015, 136, "romance", listaEstudios3);

    ArrayList<Pelicula> listaPeliculas = new ArrayList<>();
    listaPeliculas.add(p1);
    listaPeliculas.add(p2);
    listaPeliculas.add(p3);
}

public static void peliMasLarga(){
    for (int i = 0; i < ; i++) {
        
    }
}
public static void mayorNumProducidas(){
    
}
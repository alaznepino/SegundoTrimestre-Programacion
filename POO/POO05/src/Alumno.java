import java.time.LocalDate;
import java.util.ArrayList;

public class Alumno extends Persona{
    private ArrayList<Libro> listaLibrosAlquilados;

    public Alumno() {
    }

    public Alumno(int dni, String nombre, LocalDate fechaNac, String paisNac, ArrayList<Libro> listaLibrosAlquilados) {
        super(dni, nombre, fechaNac, paisNac);
        this.listaLibrosAlquilados = listaLibrosAlquilados;
    }

    public ArrayList<Libro> getListaLibrosAlquilados() {
        return listaLibrosAlquilados;
    }

    public void setListaLibrosAlquilados(ArrayList<Libro> listaLibrosAlquilados) {
        this.listaLibrosAlquilados = listaLibrosAlquilados;
    }
}

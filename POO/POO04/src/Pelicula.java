import java.util.ArrayList;

public class Pelicula {
    private String titulo;
    private int anio;
    private int duracion;
    private String tipo;

    // relacion
    private ArrayList<Estudio> listaEstudios;

    public Pelicula() {
    }

    public Pelicula(String titulo, int anio, int duracion, String tipo, ArrayList<Estudio> listaEstudios) {
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.tipo = tipo;
        this.listaEstudios = listaEstudios;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public ArrayList<Estudio> getListaEstudios() {
        return listaEstudios;
    }

    public void setListaEstudios(ArrayList<Estudio> listaEstudios) {
        this.listaEstudios = listaEstudios;
    }
}

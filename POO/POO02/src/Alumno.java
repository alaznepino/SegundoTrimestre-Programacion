import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Alumno {
    private int codigo;
    private String nombre;
    private String domicilio;
    private int telefono;

    public Alumno() {
    }

    public Alumno(int codigo, String nombre, String domicilio, int telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo >= 100 && codigo <= 999) { // aquí va la validación.
            this.codigo = codigo;
        } else {
            System.out.println("El código no es válido");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
//        Pattern pat = Pattern.compile();
//        Matcher mat
//        if(!Matcher.)
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}

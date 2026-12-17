public class Persona {
    private String nombre;
    private int dNacimiento;
    private int mNacimiento;
    private int aNacimiento;
    private String direccion;
    private int codPostal;
    private String ciudad;

    public Persona(String nombre, String ciudad, int codPostal, String direccion, int aNacimiento, int mNacimiento, int dNacimiento) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codPostal = codPostal;
        this.direccion = direccion;
        this.aNacimiento = aNacimiento;
        this.mNacimiento = mNacimiento;
        this.dNacimiento = dNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getdNacimiento() {
        return dNacimiento;
    }

    public void setdNacimiento(int dNacimiento) {
        this.dNacimiento = dNacimiento;
    }

    public int getmNacimiento() {
        return mNacimiento;
    }

    public void setmNacimiento(int mNacimiento) {
        this.mNacimiento = mNacimiento;
    }

    public int getaNacimiento() {
        return aNacimiento;
    }

    public void setaNacimiento(int aNacimiento) {
        this.aNacimiento = aNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getCodPostal() {
        return codPostal;
    }

    public void setCodPostal(int codPostal) {
        this.codPostal = codPostal;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    //crear aqui un metodo que devuelva la edad con localdate
    //crear metodo de mayor de edad
    //crear metodo de ciudad

}

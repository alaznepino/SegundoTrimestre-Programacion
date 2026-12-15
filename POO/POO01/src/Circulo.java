import static java.lang.Math.PI;

public class Circulo {
    private static double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double calcularCircunferencia(){
        return 2 * PI * radio;
    }
    public double calcularArea(){
        return PI * radio * radio;
    }
    public double calcularVolumen(){ return 4 * PI * radio * radio * radio / 3; }
}

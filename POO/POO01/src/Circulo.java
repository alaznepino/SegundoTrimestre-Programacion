public class Circulo {
    private static double radio;
    private static final double PI = 3.14;


    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getPI() {
        return PI;
    }

    public static double calcularCircunferencia(){
        return 2 * PI * radio;
    }

    public static double calcularArea(){
        return PI * radio * radio;
    }
    public static double calcularVolumen(){
        return 4 * PI * radio * radio * radio / 3;
    }
}

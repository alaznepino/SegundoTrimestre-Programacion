//Escribe un programa que pida los datos necesarios para calcular la
//longitud de una circunferencia (2 * PI * radio), su area ( PI * radio * ´
//radio) y el volumen de una esfera (4 * PI * radio * radio * radio / 3)
void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Dime el radio que quieres calcular");
    double radio = sc.nextDouble();

    Circulo c1 = new Circulo(radio);
    System.out.println("El área es " + c1.calcularArea());
    System.out.println("La circunferencia es " + c1.calcularCircunferencia());
    System.out.println("El volumen de la esfera es " + c1.calcularVolumen());
}

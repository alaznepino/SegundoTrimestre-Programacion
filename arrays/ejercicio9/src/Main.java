//Programa que simule temperaturas registradas en diferentes ciudades
//durante varios días y horas. Los datos de entrada son:
//Las ciudades.
//El número de días.
//Las temperaturas registradas para cada ciudad, día y hora.
//Los datos de salida seran:
//La temperatura media por ciudad.
//La temperatura media por día

import java.util.Scanner;

public class Main {
    public static String[] ciudades;
    public static double[][][] temperatura;
    public static Scanner sc;

    public static int numCiudades;
    public static int numDias;

    public static void main(String[] args) {
        try {
            sc = new Scanner(System.in);
            rellenarCiudad();
            rellenarDias();
            rellenarTemp();
            temperMediaCiudad();
            temperMediaDia();
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error");
        }
    }
    public static void rellenarCiudad(){
        System.out.println("Cuántas ciudades vas a introducir?");
        numCiudades = sc.nextInt();
        sc.nextLine();

        ciudades = new String[numCiudades];
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Escribe el nombre de la ciudad " + i);
            ciudades[i] = sc.nextLine();
        }
    }

    public static void rellenarDias(){
        System.out.println("Cuántos días vas a registrar?");
        numDias = sc.nextInt();

        temperatura = new double[ciudades.length][numDias][2];
    }

    public static void rellenarTemp(){
        for (int i = 0; i < temperatura.length; i++) { // recorre el array entero
            for (int j = 0; j < temperatura[i].length; j++) {
                for (int k = 0; k < temperatura[i][j].length; k++) {
                    System.out.println("Rellena la temperatura de la ciudad " + ciudades[i] + " en el dia " + j + " a la hora " + k);
                    temperatura[i][j][k] = sc.nextDouble();
                }
            }
        }
    }

    public static void temperMediaCiudad(){

        for (int i = 0; i < temperatura.length; i++) {
            double suma = 0;
            for (int j = 0; j < temperatura[i].length; j++) {
                for (int k = 0; k < temperatura[i][j].length; k++) {
                    suma = suma + temperatura[i][j][k];
                }
            }
            System.out.println("Media ciudad " + ciudades[i] + ": " + (suma / (numDias * 2)));
        }

    }

    public static void temperMediaDia(){
        for (int i = 0; i < numDias; i++) {
            double suma = 0;
            for (int j = 0; j < temperatura.length; j++) {
                for (int k = 0; k < temperatura[j][i].length; k++) {
                    suma = suma + temperatura[j][i][k];
                }
            }
            System.out.println("Media día " + (i + 1) + ": " + (suma / (numCiudades * 2)));
        }

    }
}
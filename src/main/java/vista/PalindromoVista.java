package vista;

import java.util.Scanner;

public class PalindromoVista {

    private Scanner scanner;

    public PalindromoVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        System.out.println("===================================================");
        System.out.println("VERIFICADOR DE PALÍNDROMOS EN JAVA | ALFREDO GARCÍA");
        System.out.println("===================================================");
        System.out.println();
    }

    public String solicitarFrase() {
        System.out.print("Ingrese una frase para verificar si es palíndromo: ");
        return scanner.nextLine();
    }

    public void mostrarResultadoPositivo(String frase) {
        System.out.println();
        System.out.println("-----------------------------------------------");
        System.out.println("\"" + frase + "\"");
        System.out.println("La palabra o frase que ingresaste en un palíndromo :)");
        System.out.println("-----------------------------------------------");
    }

    public void mostrarResultadoNegativo(String frase) {
        System.out.println();
        System.out.println("-----------------------------------------------");
        System.out.println("\"" + frase + "\"");
        System.out.println("La frase que ingresaste no es palíndromo :(");
        System.out.println("-----------------------------------------------");
    }


    public void cerrar() {
        scanner.close();
    }
}


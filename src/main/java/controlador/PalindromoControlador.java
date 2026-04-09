package controlador;

import modelo.PalindromoModelo;
import vista.PalindromoVista;

public class PalindromoControlador {

    private PalindromoModelo modelo;
    private PalindromoVista vista;

    // Constructor recibe modelo y vista para coordinar la aplicación
    public PalindromoControlador(PalindromoModelo modelo, PalindromoVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    // Ejecuta el flujo: muestra bienvenida, solicita entrada, verifica y muestra resultado
    public void ejecutar() {
        vista.mostrarBienvenida();

        String frase = vista.solicitarFrase();

        // Procesa la frase y muestra el resultado correspondiente
        if (modelo.esPalindromo(frase)) {
            vista.mostrarResultadoPositivo(frase);
        } else {
            vista.mostrarResultadoNegativo(frase);
        }

        vista.cerrar();
    }
}


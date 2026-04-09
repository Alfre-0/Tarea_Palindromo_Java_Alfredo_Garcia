import controlador.PalindromoControlador;
import modelo.PalindromoModelo;
import vista.PalindromoVista;

public class Main {

    public static void main(String[] args) {
        // Crear instancias: modelo contiene lógica, vista maneja interfaz de usuario
        PalindromoModelo modelo = new PalindromoModelo();
        PalindromoVista vista = new PalindromoVista();
        
        // Crear controlador que coordina modelo y vista
        PalindromoControlador controlador = new PalindromoControlador(modelo, vista);

        // Iniciar flujo de la aplicación
        controlador.ejecutar();
    }
}


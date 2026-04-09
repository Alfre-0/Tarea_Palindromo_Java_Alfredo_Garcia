package modelo;

public class PalindromoModelo {

    // Método para limpiar la frase: elimina espacios, puntos, comas y convierte a minúsculas
    public String limpiarFrase(String frase) {
        if (frase == null) {
            return "";
        }
        // La expresión: [\\s.,] elimina espacios (\s), puntos (.) y comas (,)
        // toLowerCase() convierte a minúsculas para comparación (case-insensitive)
        return frase.replaceAll("[\\s.,]", "").toLowerCase();
    }

    public boolean esPalindromo(String frase) {
        String fraseLimpia = limpiarFrase(frase);

        // Si la frase limpia esta vacía, la consideraremos palíndromo por simplicidad (ej: solo espacios o signos de puntuación)
        if (fraseLimpia.isEmpty()) {
            return true;
        }

        // Verifica si es palíndromo usando Pila: inserta caracteres, luego compara de atrás hacia adelante
        Pila pila = new Pila("pila");

        // Insertar caracteres en pila
        for (int i = 0; i < fraseLimpia.length(); i++) {
            pila.push(fraseLimpia.charAt(i));
        }

        // Como la pila es LIFO, al sacar los caracteres con .pop()(elimina y devuelve) se comparan con la frase limpia de izquierda a derecha
        for (int i = 0; i < fraseLimpia.length(); i++) {
            try {
                // Con (Character) hacemos un cast ya que Pila usa Object, y al sacar un elemento hay que especificar que lo tratamos como Character
                Character caracterPila = (Character) pila.pop();
                if (fraseLimpia.charAt(i) != caracterPila) {
                    return false;
                }
                // Si la pila está vacía y se intenta hacer pop(), se lanza ExceptionListaVacia (incluida en el código)
            } catch (ExceptionListaVacia e) {
                return false;
            }
        }
        // Si llegamos aquí, todos los caracteres coinciden, es un palíndromo
        return true;
    }
}


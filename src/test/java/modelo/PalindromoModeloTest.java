package modelo;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PalindromoModeloTest {

    private PalindromoModelo modelo;

    @Before
    public void setUp() {
        modelo = new PalindromoModelo();
    }

    // Prueba palíndromo simple
    @Test
    public void testPalindromeSimple() {
        assertTrue(modelo.esPalindromo("oso"));
    }

    // Prueba case-insensitive con mayúsculas
    @Test
    public void testPalindromeConMayusculas() {
        assertTrue(modelo.esPalindromo("AMA"));
    }

    // Prueba eliminación de espacios
    @Test
    public void testPalindromeConEspacios() {
        assertTrue(modelo.esPalindromo("a ma"));
    }

    // Prueba palíndromo complejo
    @Test
    public void testPalindromeComplejo() {
        assertTrue(modelo.esPalindromo("A man, a plan, a canal Panama"));
    }

    // Prueba palíndromo de artículo compartido
    @Test
    public void testPalindromeFrase() {
        assertTrue(modelo.esPalindromo("Atar a la rata"));
    }

    // Prueba que detecta no-palíndromo
    @Test
    public void testNoPalindromeHola() {
        assertFalse(modelo.esPalindromo("hola"));
    }

    // Prueba caso especial: cadena vacía
    @Test
    public void testPalindromeVacio() {
        assertTrue(modelo.esPalindromo(""));
    }

    // Prueba método limpiarFrase
    @Test
    public void testLimpiarFrase() {
        String resultado = modelo.limpiarFrase("A man, a plan, a canal Panama");
        assertEquals("amanaplanacanalpanama", resultado);
    }
}




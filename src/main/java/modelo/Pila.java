package modelo;

public class Pila extends Lista {

    public Pila() {
        super("pila");
    }

    public Pila(String nombre) {
        super(nombre);
    }

    public void push(Object dato) {
        insertarAlFrente(dato);
    }

    public Object pop() throws ExceptionListaVacia {
        return removerDelFrente();
    }

    @Override
    public boolean estaVacia() {
        return super.estaVacia();
    }

    @Override
    public void imprimir() {
        super.imprimir();
    }
}


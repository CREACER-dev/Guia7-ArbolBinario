package ColaEnlazada;

public class Nodo<T> {
    
    T dato;
    Nodo<T> refSiguiente;
    
    public Nodo(T dato) {
        this.dato = dato;
        this.refSiguiente = null;
    }
    
    public T getDato() {
        return dato;
    }
}
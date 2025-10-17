package ArbolBinario;

public class Nodo<T> {
    
    public T dato;
    public Nodo izquierdo;
    public Nodo derecho;
    
    public Nodo(T dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}

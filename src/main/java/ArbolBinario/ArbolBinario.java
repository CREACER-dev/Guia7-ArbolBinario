package ArbolBinario;

public class ArbolBinario <T> {
    
    Nodo raiz;
    
    public ArbolBinario() {
        this.raiz = null;
    }
    
    public ArbolBinario(T dato) {
        raiz = new Nodo<>(dato);
    }
    
    public boolean isEmpty() {
        return (raiz == null);
    }
}

package FrontEnd;

public class Nodo<T> {
    
    ArbolBinario.Nodo<T> nodo;
    int posX;
    int posY;
    int radio;
    
    public Nodo(int posX, int posY, int radio, ArbolBinario.Nodo<T> nodo) {
        this.posX = posX;
        this.posY = posY;
        this.radio = radio;
        this.nodo = nodo;
    }
}

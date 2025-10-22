package FrontEnd;

public class Nodo<T> {
    
    int posX;
    int posY;
    int radio;
    T valor;
    
    public Nodo(int posX, int posY, int radio, T valor) {
        this.posX = posX;
        this.posY = posY;
        this.radio = radio;
        this.valor = valor;
    }
}

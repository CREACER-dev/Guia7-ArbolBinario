package ArbolBinario;

public class Nodo<T> {
    
    public T dato;
    public Nodo<T> izquierdo;
    public Nodo<T> derecho;
    
    int posX;
    int posY;
    int diametro;
    int centroX;
    int centroY;
    int posInLevel;
    
    public Nodo(T dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
    
    public void setDatosPos( int posInLevel, int posX, int posY, int diametro){
        this.posInLevel = posInLevel;
        this.posX = posX;
        this.posY = posY;
        this.diametro = diametro;
        getCentro();
    }
    
    private void getCentro() {
        centroX = posX + (diametro / 2);
        centroY = posY + (diametro / 2);
    }
}

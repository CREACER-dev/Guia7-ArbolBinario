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
    int espacioPorNivel;
    
    public Nodo(T dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
    
    public void setDatosPos( int posInLevel, int posX, int posY, int diametro, int espacioPorNivel){
        this.posInLevel = posInLevel;
        this.posX = posX;
        this.posY = posY;
        this.diametro = diametro;
        this.espacioPorNivel = espacioPorNivel;
        getCentro();
    }
    
    private void getCentro() {
        centroX = posX + (diametro / 2);
        centroY = posY + (espacioPorNivel / 2);
    }
    
    public int getPosX() {
        return posX;
    }
    
    public int getPosY() {
        return posY;
    }
    
    public int getCentroX() {
        return centroX;
    }
    
    public int getCentroY() {
        return centroY;
    }
    
    public int getPosInLevel() {
        return posInLevel;
    }
    
    public int getEspacioPorNivel() {
        return espacioPorNivel;
    }
}

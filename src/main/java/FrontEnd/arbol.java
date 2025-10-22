package FrontEnd;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.*;

public class Arbol<T> extends JPanel {
    
    private int ancho;
    private int alto;
    private int nivelArbol;
    private Cola<T> recorrido;
    
    public void setNivelArbol(int nivelArbol) {
        this.nivelArbol = nivelArbol;
    }
    
    public void setRecorrido(Cola<T> recorrido){
        this.recorrido = recorrido;
    }
    
    private void distanciaNodos(int nivelArbol){
        
    }
    
    private void nodo(Graphics2D g2d, int radio){
        g2d.fillOval(ancho / 5, alto / 5, nivelArbol, radio);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        ancho = getWidth();
        alto = getHeight();
        
        g2d.fillRect(ancho/2, alto/2, 12, 12);
        g2d.drawLine(0, 0, 100, 70);
        nodo(g2d, 50);
    }
}

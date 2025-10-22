package FrontEnd;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.Cola;
import ArbolBinario.ArbolBusquedaBinaria;
import java.util.HashMap;

public class Arbol<T extends Comparable<T>> extends JPanel {

    private int ancho;
    private int alto;
    private HashMap<Integer, Cola<ArbolBinario.Nodo<T>>> ordenPorNivel;
    private HashMap<Integer, FrontEnd.Nodo<T>> ordenNivel;
    private Cola<ArbolBinario.Nodo<T>> recorrido;
    private ArbolBusquedaBinaria<T> arbol;

    public Arbol(ArbolBusquedaBinaria<T> arbol, Cola<ArbolBinario.Nodo<T>> recorrido) {
        this.arbol = arbol;
        this.recorrido = recorrido;
        ordenPorNivel = new HashMap<>();
        ordenarPorNivel();
    }

    private void ordenarPorNivel() {
        Cola<ArbolBinario.Nodo<T>> temp = arbol.levelOrder();
        for (int i = 0; i <= arbol.height(); i++) {
            Cola<ArbolBinario.Nodo<T>> colaTemp = new Cola<>();
            int depth = i;
            while (depth == i) {
                try {
                    colaTemp.queue(temp.dequeue().getDato());
                    depth = arbol.depth(temp.peek().getDato().dato);
                } catch (java.lang.RuntimeException ex) {
                    System.out.println(ex);
                    break;
                }
            }
            ordenPorNivel.put(i, colaTemp);
        }
    }

    private void distanciaNodos() {

    }

    private void nodo(Graphics2D g2d, int radio) {
        g2d.fillOval(ancho / 5, alto / 5, radio, radio);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        ancho = getWidth();
        alto = getHeight();

        g2d.fillRect(ancho / 2, alto / 2, 12, 12);
        g2d.drawLine(0, 0, 100, 70);
        nodo(g2d, 50);
    }
}

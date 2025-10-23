package FrontEnd;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.Cola;
import ArbolBinario.ArbolBusquedaBinaria;
import java.util.HashMap;
import java.util.ArrayList;

public class Arbol<T extends Comparable<T>> extends JPanel {

    private int ancho;
    private int alto;
    private int nivelArbol;
    private int diametro;
    private int espacioPorNivel;
    private HashMap<Integer, ArrayList<ArbolBinario.Nodo<T>>> ordenPorNivel;
    private Cola<ArbolBinario.Nodo<T>> recorrido;
    private ArbolBusquedaBinaria<T> arbol;

    public Arbol(ArbolBusquedaBinaria<T> arbol, Cola<ArbolBinario.Nodo<T>> recorrido) {
        this.arbol = arbol;
        this.recorrido = recorrido;
        ordenPorNivel = new HashMap<>();
        nivelArbol = arbol.height();
        ordenarPorNivel();
    }

    private void ordenarPorNivel() {
        Cola<ArbolBinario.Nodo<T>> temp = arbol.levelOrder();
        for (int i = 0; i <= arbol.height(); i++) {
            ArrayList<ArbolBinario.Nodo<T>> arrayTemp = new ArrayList<>();
            int depth = i;
            while (depth == i) {
                try {
                    ArbolBinario.Nodo<T> nodo = temp.dequeue().getDato();
                    arrayTemp.add(nodo);
                    depth = arbol.depth(temp.peek().getDato().dato);
                } catch (java.lang.RuntimeException ex) {
                    System.out.println(ex);
                    break;
                }
            }
            ordenPorNivel.put(i, arrayTemp);
        }
    }

    private int getDiametro() {
        int cantidadNodos = getCantidadNodos();
        return (ancho / cantidadNodos);
    }

    private int getCantidadNodos() {
        int cantidadNodos = 0;
        for (int i = 0; i < nivelArbol; i++) {
            cantidadNodos += Math.pow(2, i);
        }
        return cantidadNodos;
    }

    private void nodo(Graphics2D g2d) {
        int posX = 0;
        int cantidadNodos = getCantidadNodos();
        for (int i = 0; i < cantidadNodos; i++) {
            posX = (ajusteHorizontal() / 2) + (diametro * i);
            g2d.fillOval(posX, alto / 2, diametro, diametro);
        }
        //g2d.drawString("Espacio ocupado por nodos: " + (cantidadNodos * diametro), 200, 34);
        //g2d.drawString("Resto para ajustar: " + (ancho - (cantidadNodos * diametro)), 200, 46);
    }

    private void dividirTablero(Graphics2D g2d) {
        int niveles = (2 * nivelArbol) + 1;
        for (int i = 1; i < niveles; i++) {
            g2d.drawLine(
                    (ajusteHorizontal() / 2), 
                    (ajusteVertical() / 2) + (espacioPorNivel * i), 
                    ancho + (ajusteHorizontal() / 2), 
                    (ajusteVertical() / 2) + (espacioPorNivel * i)
            );
        }
        int verticales = getCantidadNodos();
        for (int i = 1; i < verticales; i++) {
            g2d.drawLine(
                    (ajusteHorizontal() / 2) + (diametro * i), 
                    (ajusteVertical() / 2), 
                    (ajusteHorizontal() / 2) + (diametro * i), 
                    alto + (ajusteVertical() / 2)
            );
        }
    }
    
    private int ajusteHorizontal() {
        int ajuste = getWidth() - ancho;
        return (ajuste == 0 ? 30 : ajuste);
    }
    
    private int ajusteVertical() {
        int ajuste = getHeight() - alto;
        return (ajuste == 0 ? 30 : ajuste);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        ancho = getWidth() - (getWidth() % getCantidadNodos());
        alto = getHeight() - (getHeight() % ((2 * nivelArbol) + 1));
        diametro = getDiametro();
        espacioPorNivel = alto / ((2 * nivelArbol) + 1);

        dividirTablero(g2d);

        nodo(g2d);
        g2d.drawRect(ajusteHorizontal() / 2, ajusteVertical() / 2, ancho, alto);
        //g2d.drawString("Ancho: " + ancho, 10, 10);
        //g2d.drawString("Alto: " + alto, 10, 22);
        //g2d.drawString("Nivel arbol: " + nivelArbol, 10, 34);
        //g2d.drawString("Diametro nodo: " + diametro, 10, 46);
        //g2d.drawString("Espacio por nivel: " + espacioPorNivel, 200, 10);
        //g2d.drawString("Cantidad nodos arbol: " + getCantidadNodos(), 200, 22);
    }
}

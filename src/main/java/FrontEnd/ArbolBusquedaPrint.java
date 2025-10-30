package FrontEnd;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.Cola;
import ArbolBusqueda.ArbolBusquedaBinaria;
import java.awt.Color;
import java.awt.FontMetrics;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

public class ArbolBusquedaPrint<T extends Comparable<T>> extends JPanel {

    private int ancho;
    private int alto;
    private int nivelArbol;
    private int diametro;
    private int espacioPorNivel;
    private int cantidadNodos;
    private ArrayList<Color> colors;
    private HashMap<Integer, ArrayList<ArbolBusqueda.Nodo<T>>> ordenPorNivel;
    private ArbolBusquedaBinaria<T> arbol;

    public ArbolBusquedaPrint(ArbolBusquedaBinaria<T> arbol) {
        this.arbol = arbol;
        ordenPorNivel = new HashMap<>();
        colors = new ArrayList<>(Arrays.asList(
                Color.decode("#64B5F6"),
                Color.decode("#81C784"),
                Color.decode("#FFB74D"),
                Color.decode("#BA68C8"),
                Color.decode("#4DB6AC"),
                Color.decode("#FF8A65"),
                Color.decode("#7986CB"),
                Color.decode("#A1887F"),
                Color.decode("#4FC3F7"),
                Color.decode("#AED581")
        ));
        nivelArbol = arbol.height();
        cantidadNodos = getCantidadNodos();
        ordenarPorNivel();
    }

    private void ordenarPorNivel() {
        Cola<ArbolBusqueda.Nodo<T>> temp = arbol.levelOrder();
        for (int i = 0; i <= arbol.height(); i++) {
            ArrayList<ArbolBusqueda.Nodo<T>> arrayTemp = new ArrayList<>();
            int depth = i;
            while (depth == i) {
                try {
                    ArbolBusqueda.Nodo<T> nodo = temp.dequeue().getDato();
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

    private void posNodo() {
        for (Integer nivel : ordenPorNivel.keySet()) {
            Color colorTemp = colors.get(nivel);
            for (ArbolBusqueda.Nodo<T> nodo : ordenPorNivel.get(nivel)) {
                int posInLevel = arbol.findPosNodo(arbol.getRaiz(), nodo, 1);
                int posX = getPosX(nivel, posInLevel);
                int posY = getPosY(nivel);
                nodo.setDatosPos(posInLevel, posX, posY, diametro, espacioPorNivel, colorTemp);
            }
        }
    }

    private void graficarNodos(Graphics2D g2d) {
        FontMetrics fm = g2d.getFontMetrics();
        int altoLetras = fm.getHeight();
        int anchoLetras;
        Cola<ArbolBusqueda.Nodo<T>> temp = arbol.levelOrder();
        while (!temp.isEmpty()) {
            ArbolBusqueda.Nodo<T> nodo = temp.dequeue().getDato();
            g2d.setColor(nodo.getColor());
            g2d.fillOval(nodo.getPosX(), nodo.getPosY(), diametro, espacioPorNivel);
            g2d.setColor(Color.BLACK);
            graficarLinea(g2d, nodo);
            anchoLetras = fm.stringWidth(nodo.dato.toString());
            g2d.drawString(
                    nodo.dato.toString(),
                    nodo.getCentroX() - (anchoLetras / 2),
                    nodo.getCentroY() + (altoLetras / 4)
            );
        }
    }

    private void graficarLinea(Graphics2D g2d, ArbolBusqueda.Nodo<T> nodoHijo) {
        ArbolBusqueda.Nodo<T> nodoPadre = arbol.findParent(arbol.getRaiz(), nodoHijo);
        if (nodoPadre != nodoHijo) {
            int centroXPadre = nodoPadre.getCentroX();
            int centroYPadre = nodoPadre.getPosY() + espacioPorNivel;
            int centroXHijo = nodoHijo.getCentroX();
            int centroYHijo = nodoHijo.getPosY();
            g2d.drawLine(centroXPadre, centroYPadre, centroXPadre, centroYPadre + (espacioPorNivel / 2));
            g2d.drawLine(centroXPadre, centroYPadre + (espacioPorNivel / 2), centroXHijo, centroYPadre + (espacioPorNivel / 2));
            g2d.drawLine(centroXHijo, centroYHijo - (espacioPorNivel / 2), centroXHijo, centroYHijo);
        }
    }

    private int getDiametro() {
        return (ancho / cantidadNodos);
    }

    private int getCantidadNodos() {
        int temp = 0;
        for (int i = 0; i <= nivelArbol; i++) {
            temp += Math.pow(2, i);
        }
        return temp;
    }

    private int getPosX(int nivel, int numeroNodo) {
        int divisionNivel = (int) Math.pow(2, (nivel + 1));
        int resto = (int) Math.pow(2, (nivel + 1)) - 1;
        int temp = (numeroNodo - 1) * 2;
        int posX = (ajusteHorizontal() / 2) + (((cantidadNodos - resto) / divisionNivel) * (diametro * (numeroNodo + (numeroNodo - 1)))) + (diametro * temp);
        return posX;
    }

    private int getPosY(int nivel) {
        return ((ajusteVertical() / 2) + (espacioPorNivel * (nivel * 2)));
    }

    private int ajusteHorizontal() {
        int ajuste = getWidth() - ancho;
        return ajuste;
    }

    private int ajusteVertical() {
        int ajuste = getHeight() - alto;
        return ajuste;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        ancho = (getWidth() - 20) - ((getWidth() - 20) % cantidadNodos);
        alto = (getHeight() - 20) - ((getHeight() - 20) % ((2 * nivelArbol) + 1));
        espacioPorNivel = alto / ((2 * nivelArbol) + 1);
        diametro = getDiametro();

        posNodo();
        graficarNodos(g2d);
    }
}

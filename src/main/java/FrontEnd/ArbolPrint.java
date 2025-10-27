package FrontEnd;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.Cola;
import ArbolBinario.ArbolBusquedaBinaria;
import java.awt.FontMetrics;
import java.util.HashMap;
import java.util.ArrayList;

public class ArbolPrint<T extends Comparable<T>> extends JPanel {

    private int ancho;
    private int alto;
    private int nivelArbol;
    private int diametro;
    private int espacioPorNivel;
    private int cantidadNodos;
    private HashMap<Integer, ArrayList<ArbolBinario.Nodo<T>>> ordenPorNivel;
    private ArbolBusquedaBinaria<T> arbol;

    public ArbolPrint(ArbolBusquedaBinaria<T> arbol) {
        this.arbol = arbol;
        ordenPorNivel = new HashMap<>();
        nivelArbol = arbol.height();
        cantidadNodos = getCantidadNodos();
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

    private void posNodo() {
        for (Integer nivel : ordenPorNivel.keySet()) {
            for (ArbolBinario.Nodo<T> nodo : ordenPorNivel.get(nivel)) {
                int posInLevel = arbol.findPosNodo(arbol.getRaiz(), nodo, 1);
                int posX = getPosX(nivel, posInLevel);
                int posY = getPosY(nivel);
                nodo.setDatosPos(posInLevel, posX, posY, diametro, espacioPorNivel);
            }
        }
    }

    private void graficarNodos(Graphics2D g2d) {
        FontMetrics fm = g2d.getFontMetrics();
        int altoLetras = fm.getHeight();
        int anchoLetras;
        Cola<ArbolBinario.Nodo<T>> temp = arbol.levelOrder();
        while (!temp.isEmpty()) {
            ArbolBinario.Nodo<T> nodo = temp.dequeue().getDato();
            g2d.drawRect(nodo.getPosX(), nodo.getPosY(), diametro, espacioPorNivel);
            graficarLinea(g2d, nodo);
            /* Se comentan línas de prueba para centrar las letras
            g2d.drawLine(
                    nodo.getCentroX(),
                    nodo.getPosY(),
                    nodo.getCentroX(),
                    nodo.getPosY() + espacioPorNivel
            );
            g2d.drawLine(
                    nodo.getPosX(),
                    nodo.getCentroY(),
                    nodo.getPosX() + diametro,
                    nodo.getCentroY()
            );
            */
            anchoLetras = fm.stringWidth(nodo.dato.toString());
            g2d.drawString(
                    nodo.dato.toString(),
                    nodo.getCentroX() - (anchoLetras / 2),
                    nodo.getCentroY() + (altoLetras / 4)
            );
        }
    }
    
    private void graficarLinea(Graphics2D g2d, ArbolBinario.Nodo<T> nodoHijo) {
        ArbolBinario.Nodo<T> nodoPadre = arbol.findParent(arbol.getRaiz(), nodoHijo);
        if (nodoPadre != nodoHijo) {
            int centroXPadre = nodoPadre.getCentroX();
            int centroYPadre = nodoPadre.getPosY() + espacioPorNivel;
            int centroXHijo = nodoHijo.getCentroX();
            int centroYHijo = nodoHijo.getPosY();
            g2d.drawLine(centroXPadre, centroYPadre, centroXHijo, centroYHijo);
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
        diametro = getDiametro();
        espacioPorNivel = alto / ((2 * nivelArbol) + 1);

        //dividirTablero(g2d);
        posNodo();
        graficarNodos(g2d);

        /*
        g2d.drawString("Ancho: " + ancho, (ajusteHorizontal()), 10);
        g2d.drawString("Alto: " + alto, (ajusteHorizontal()), 22);
        g2d.drawString("Nivel arbol: " + nivelArbol, (ajusteHorizontal()), 34);
        g2d.drawString("Diametro nodo: " + diametro, (ajusteHorizontal()), 46);
        g2d.drawString("Espacio por nivel: " + espacioPorNivel, 200 + (ajusteHorizontal()), 10);
        g2d.drawString("Cantidad nodos arbol: " + cantidadNodos, 200 + (ajusteHorizontal()), 22);
        */
    }
}

/*
    private void dividirTablero(Graphics2D g2d) {
        int niveles = (2 * nivelArbol) + 1;
        for (int i = 1; i <= niveles; i++) {
            g2d.drawString(Integer.toString(i), (ajusteHorizontal() / 2), (ajusteVertical() / 2) + (espacioPorNivel * i));
        }
        for (int i = 1; i <= cantidadNodos; i++) {
            g2d.drawString(Integer.toString(i + 1), (ajusteHorizontal() / 2) + (diametro * i), (ajusteVertical() / 2) + 10);
        }
        g2d.drawRect(ajusteHorizontal() / 2, ajusteVertical() / 2, ancho, alto);
        for (int nivel = 0; nivel <= nivelArbol; nivel++) {
            int numeroNodo = 1;
            int divisionNivel = (int) Math.pow(2, (nivel + 1));
            int resto = (int) Math.pow(2, (nivel + 1)) - 1;
            while (numeroNodo <= Math.pow(2, nivel)) {
                int temp = (numeroNodo - 1) * 2;
                int posX = (ajusteHorizontal() / 2) + (((cantidadNodos - resto) / divisionNivel) * (diametro * (numeroNodo + (numeroNodo - 1)))) + (diametro * temp);
                int posY = (ajusteVertical() / 2) + (espacioPorNivel * (nivel * 2));
                g2d.drawRect(posX, posY, diametro, espacioPorNivel);
                numeroNodo++;
            }
        }
        g2d.fillRect(getPosX(0, 1), getPosY(0), diametro, espacioPorNivel);
    }
 */

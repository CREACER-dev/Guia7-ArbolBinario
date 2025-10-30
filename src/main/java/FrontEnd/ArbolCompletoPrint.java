package FrontEnd;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ColaEnlazada.Cola;
import ArbolCompleto.ArbolBinarioCompleto;
import ArbolCompleto.Nodo;
import java.awt.Color;
import java.awt.FontMetrics;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Clase para graficar un Árbol Binario Completo en un JPanel.
 * Inserta los nodos por niveles (izquierda a derecha).
 */
public class ArbolCompletoPrint<T> extends JPanel {

    private int ancho;
    private int alto;
    private int nivelArbol;
    private int diametro;
    private int espacioPorNivel;
    private int cantidadNodos;
    private ArrayList<Color> colors;
    private HashMap<Integer, ArrayList<Nodo<T>>> ordenPorNivel;
    private ArbolBinarioCompleto<T> arbol;

    public ArbolCompletoPrint(ArbolBinarioCompleto<T> arbol) {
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

    /**
     * Organiza los nodos por nivel usando el recorrido por niveles.
     */
    private void ordenarPorNivel() {
        Cola<Nodo<T>> temp = arbol.levelOrder();
        int niveles = arbol.height();
        for (int i = 0; i <= niveles; i++) {
            ordenPorNivel.put(i, new ArrayList<>());
        }

        // Repartir los nodos según su nivel
        Cola<Nodo<T>> recorrido = arbol.levelOrder();
        int nivelActual = 0;
        int nodosEnNivel = 1;
        int contador = 0;

        while (!recorrido.isEmpty()) {
            Nodo<T> nodo = recorrido.dequeue().getDato();
            ordenPorNivel.get(nivelActual).add(nodo);
            contador++;

            if (contador == nodosEnNivel) {
                contador = 0;
                nodosEnNivel *= 2;
                nivelActual++;
            }
        }
    }

    /**
     * Calcula y asigna posición (x, y) a cada nodo según su nivel y posición relativa.
     */
    private void posNodo() {
        for (Integer nivel : ordenPorNivel.keySet()) {
            Color colorTemp = colors.get(nivel % colors.size());
            ArrayList<Nodo<T>> listaNivel = ordenPorNivel.get(nivel);
            for (int i = 0; i < listaNivel.size(); i++) {
                Nodo<T> nodo = listaNivel.get(i);
                int posX = getPosX(nivel, i + 1);
                int posY = getPosY(nivel);
                nodo.setDatosPos(i + 1, posX, posY, diametro, espacioPorNivel, colorTemp);
            }
        }
    }

    /**
     * Dibuja todos los nodos del árbol.
     */
    private void graficarNodos(Graphics2D g2d) {
        FontMetrics fm = g2d.getFontMetrics();
        int altoLetras = fm.getHeight();

        Cola<Nodo<T>> temp = arbol.levelOrder();
        while (!temp.isEmpty()) {
            Nodo<T> nodo = temp.dequeue().getDato();
            g2d.setColor(nodo.getColor());
            g2d.fillOval(nodo.getPosX(), nodo.getPosY(), diametro, espacioPorNivel);
            g2d.setColor(Color.BLACK);
            graficarLineas(g2d, nodo);
            int anchoLetras = fm.stringWidth(nodo.dato.toString());
            g2d.drawString(
                    nodo.dato.toString(),
                    nodo.getCentroX() - (anchoLetras / 2),
                    nodo.getCentroY() + (altoLetras / 4)
            );
        }
    }

    /**
     * Dibuja las líneas entre un nodo y sus hijos.
     */
    private void graficarLineas(Graphics2D g2d, Nodo<T> nodo) {
        if (nodo.izquierdo != null) {
            g2d.drawLine(
                    nodo.getCentroX(),
                    nodo.getCentroY() + (diametro / 2),
                    nodo.getCentroX(),//nodo.izquierdo.getCentroX(),
                    nodo.getCentroY() + (diametro / 2) + (espacioPorNivel / 2)//nodo.izquierdo.getCentroY() - (diametro / 2)
            );
            g2d.drawLine(
                    nodo.getCentroX(), 
                    nodo.getCentroY() + (diametro / 2) + (espacioPorNivel / 2), 
                    nodo.izquierdo.getCentroX(), 
                    nodo.izquierdo.getCentroY() - (diametro / 2) - (espacioPorNivel / 2)
            );
            g2d.drawLine(
                    nodo.izquierdo.getCentroX(), 
                    nodo.izquierdo.getCentroY() - (diametro / 2) - (espacioPorNivel / 2), 
                    nodo.izquierdo.getCentroX(), 
                    nodo.izquierdo.getCentroY() - (diametro / 2)
            );
        }
        if (nodo.derecho != null) {
            g2d.drawLine(
                    nodo.getCentroX(),
                    nodo.getCentroY() + (diametro / 2),
                    nodo.getCentroX(),//nodo.derecho.getCentroX(),
                    nodo.getCentroY() + (diametro / 2) + (espacioPorNivel / 2)//nodo.derecho.getCentroY() - diametro / 2
            );
            g2d.drawLine(
                    nodo.getCentroX(), 
                    nodo.getCentroY() + (diametro / 2) + (espacioPorNivel / 2), 
                    nodo.derecho.getCentroX(), 
                    nodo.derecho.getCentroY() - (diametro / 2) - (espacioPorNivel / 2)
            );
            g2d.drawLine(
                    nodo.derecho.getCentroX(), 
                    nodo.derecho.getCentroY() - (diametro / 2) - (espacioPorNivel / 2), 
                    nodo.derecho.getCentroX(), 
                    nodo.derecho.getCentroY() - (diametro / 2)
            );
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
        int posX = (ajusteHorizontal() / 2)
                + (((cantidadNodos - resto) / divisionNivel)
                * (diametro * (numeroNodo + (numeroNodo - 1))))
                + (diametro * temp);
        return posX;
    }

    private int getPosY(int nivel) {
        return ((ajusteVertical() / 2) + (espacioPorNivel * (nivel * 2)));
    }

    private int ajusteHorizontal() {
        return getWidth() - ancho;
    }

    private int ajusteVertical() {
        return getHeight() - alto;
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
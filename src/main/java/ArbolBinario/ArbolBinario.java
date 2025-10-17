package ArbolBinario;

import ColaEnlazada.*;

public class ArbolBinario<T extends Comparable<T>> {

    private Nodo<T> raiz;
    private Cola<T> recorrido;

    /**
     * Método constructor para la creación de un arbol binario vacío
     */
    public ArbolBinario() {
        this.raiz = null;
        this.recorrido = new Cola<>();
    }

    /**
     * Método constructor para la creación de un árbol binario con datos
     * iniciales
     *
     * @param dato Se ingresa el dato con el que se inicializa el arbol
     */
    public ArbolBinario(T dato) {
        raiz = new Nodo<>(dato);
    }

    /**
     * Método constructor para la creación de un árbol binario a partir de un
     * arreglo de datos T
     *
     * @param datos Arreglo de datos tipo T
     */
    public ArbolBinario(T[] datos) {
        for (T dato : datos) {
            insert(dato);
        }
    }

    /**
     * Método público para la insersión de información en el arbol instanciado
     * (creado)
     *
     * @param dato Recibe como parámetro un dato del mismo tipo con el que fue
     * instanciado el árbol
     */
    public void insert(T dato) {
        if (raiz == null) {
            raiz = new Nodo<T>(dato);
            return;
        }
        insertDato(raiz, dato);
    }

    private Nodo<T> insertDato(Nodo<T> nodo, T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (nodo == null) {
            return nuevo;
        }
        if (dato.compareTo(nodo.dato) > 0) {
            nodo.derecho = insertDato(nodo.derecho, dato);
        } else {
            nodo.izquierdo = insertDato(nodo.izquierdo, dato);
        }
        return nodo;
    }

    /**
     * Método público para buscar un dato en el arbol.
     *
     * @param dato Recibe como parámetro un dato del mismo tipo con el que fue
     * instanciado el árbol
     * @return Retorna false si no se encuentra y true si se encuentra el dato
     */
    public boolean search(T dato) {
        return false;
    }

    /**
     * Método público para borrar nodos (datos) de un árbol binario
     *
     * @param dato Recibe como parámetro un dato del mismo tipo con el que fue
     * instanciado el árbol binario
     */
    public void delete(T dato) {

    }

    /**
     * Método público para recorrer el árbol binario en orden (Izquierda – Raiz
     * – Derecha)
     */
    public Cola<T> inOrden() {
        Cola<T> colaTemp = new Cola<>();
        inOrden(this.raiz);
        while (!recorrido.isEmpty()) {
            colaTemp.push(recorrido.pop().getDato());
        }
        return colaTemp;
    }

    private void inOrden(Nodo<T> nodo) {
        if (nodo.izquierdo != null) {
            inOrden(nodo.izquierdo);
        }
        recorrido.push(nodo.dato);
        if (nodo.derecho != null) {
            inOrden(nodo.derecho);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Raiz – Izquierda
     * – Derecha)
     */
    public Cola<T> preOrden() {
        Cola<T> colaTemp = new Cola<>();
        preOrden(this.raiz);
        while (!recorrido.isEmpty()) {
            colaTemp.push(recorrido.pop().getDato());
        }
        return colaTemp;
    }

    private void preOrden(Nodo<T> nodo) {
        if (nodo.izquierdo != null) {
            inOrden(nodo.izquierdo);
        }
        recorrido.push(nodo.dato);
        if (nodo.derecho != null) {
            inOrden(nodo.derecho);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Izquierda –
     * Derecha – Raiz)
     */
    public void postOrden() {

    }

    /**
     * Método público para contar los nodos de un árbol binario
     */
    public void countNodos() {

    }

    /**
     * Método público para consultar la altura del árbol binario
     */
    public void height() {

    }

    /**
     * Método público para consultar la profundidad del árbol
     */
    public void depthTree() {

    }

    public Nodo getRaiz() {
        return raiz;
    }

    /**
     * Método público para validar si el árbol está vacío o no
     *
     * @return Retorna false si no está vacío y true si tiene por lo menos un
     * elemento en el árbol
     */
    public boolean isEmpty() {
        return (raiz == null);
    }
}

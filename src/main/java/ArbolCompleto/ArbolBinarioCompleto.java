package ArbolCompleto;

import ColaEnlazada.Cola;

/**
 * Clase para la implementación de un Árbol Binario Completo.
 * 
 * A diferencia del Árbol Binario de Búsqueda, este árbol inserta
 * los datos de izquierda a derecha, por niveles (orden de anchura),
 * sin hacer comparaciones entre los valores.
 */
public class ArbolBinarioCompleto<T> {

    private Nodo<T> raiz;

    /**
     * Constructor: crea un árbol vacío.
     */
    public ArbolBinarioCompleto() {
        this.raiz = null;
    }

    /**
     * Constructor: crea un árbol con un dato inicial.
     */
    public ArbolBinarioCompleto(T dato) {
        this.raiz = new Nodo<>(dato);
    }

    /**
     * Constructor: crea un árbol a partir de un arreglo de datos.
     */
    public ArbolBinarioCompleto(T[] datos) {
        for (T dato : datos) {
            insert(dato);
        }
    }

    /**
     * Inserta un nuevo nodo en el árbol binario completo.
     * La inserción se hace por niveles (de izquierda a derecha).
     */
    public void insert(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (raiz == null) {
            raiz = nuevo;
            return;
        }

        Cola<Nodo<T>> cola = new Cola<>();
        cola.queue(raiz);

        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.dequeue().getDato();

            if (actual.izquierdo == null) {
                actual.izquierdo = nuevo;
                return;
            } else {
                cola.queue(actual.izquierdo);
            }

            if (actual.derecho == null) {
                actual.derecho = nuevo;
                return;
            } else {
                cola.queue(actual.derecho);
            }
        }
    }

    /**
     * Elimina el primer nodo encontrado con el dato indicado.
     * Mantiene la propiedad de árbol completo.
     */
    public boolean removeNode(T dato) {
        if (isEmpty()) {
            throw new RuntimeException("El árbol está vacío");
        }

        Nodo<T> nodoAEliminar = null;
        Nodo<T> ultimoNodo = null;
        Nodo<T> padreUltimo = null;

        Cola<Nodo<T>> cola = new Cola<>();
        cola.queue(raiz);

        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.dequeue().getDato();

            if (actual.dato.equals(dato)) {
                nodoAEliminar = actual;
            }
            if (actual.izquierdo != null) {
                cola.queue(actual.izquierdo);
                padreUltimo = actual;
                ultimoNodo = actual.izquierdo;
            }
            if (actual.derecho != null) {
                cola.queue(actual.derecho);
                padreUltimo = actual;
                ultimoNodo = actual.derecho;
            }
        }

        if (nodoAEliminar == null) return false;
        if (ultimoNodo == null) {
            raiz = null;
            return true;
        }

        // Reemplazar el valor del nodo eliminado por el del último nodo
        nodoAEliminar.dato = ultimoNodo.dato;

        // Eliminar la referencia al último nodo
        if (padreUltimo.derecho == ultimoNodo) padreUltimo.derecho = null;
        else padreUltimo.izquierdo = null;

        return true;
    }

    /**
     * Devuelve una cola con el recorrido en inOrder (izquierda, raíz, derecha).
     */
    public Cola<Nodo<T>> inOrder() {
        Cola<Nodo<T>> cola = new Cola<>();
        inOrder(raiz, cola);
        return cola;
    }

    private void inOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo == null) return;
        inOrder(nodo.izquierdo, cola);
        cola.queue(nodo);
        inOrder(nodo.derecho, cola);
    }

    /**
     * Devuelve una cola con el recorrido en preOrder (raíz, izquierda, derecha).
     */
    public Cola<Nodo<T>> preOrder() {
        Cola<Nodo<T>> cola = new Cola<>();
        preOrder(raiz, cola);
        return cola;
    }

    private void preOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo == null) return;
        cola.queue(nodo);
        preOrder(nodo.izquierdo, cola);
        preOrder(nodo.derecho, cola);
    }

    /**
     * Devuelve una cola con el recorrido en postOrder (izquierda, derecha, raíz).
     */
    public Cola<Nodo<T>> postOrder() {
        Cola<Nodo<T>> cola = new Cola<>();
        postOrder(raiz, cola);
        return cola;
    }

    private void postOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo == null) return;
        postOrder(nodo.izquierdo, cola);
        postOrder(nodo.derecho, cola);
        cola.queue(nodo);
    }

    /**
     * Devuelve una cola con el recorrido por niveles (de izquierda a derecha).
     */
    public Cola<Nodo<T>> levelOrder() {
        Cola<Nodo<T>> recorrido = new Cola<>();
        if (isEmpty()) return recorrido;

        Cola<Nodo<T>> pendiente = new Cola<>();
        pendiente.queue(raiz);

        while (!pendiente.isEmpty()) {
            Nodo<T> actual = pendiente.dequeue().getDato();
            recorrido.queue(actual);

            if (actual.izquierdo != null) pendiente.queue(actual.izquierdo);
            if (actual.derecho != null) pendiente.queue(actual.derecho);
        }

        return recorrido;
    }

    /**
     * Retorna el número total de nodos del árbol.
     */
    public int size() {
        return levelOrder().size();
    }

    /**
     * Retorna la altura (cantidad de niveles) del árbol.
     */
    public int height() {
        if (isEmpty()) return 0;
        int altura = 0;

        Cola<Nodo<T>> cola = new Cola<>();
        cola.queue(raiz);

        while (!cola.isEmpty()) {
            int nivel = cola.size();
            while (nivel-- > 0) {
                Nodo<T> actual = cola.dequeue().getDato();
                if (actual.izquierdo != null) cola.queue(actual.izquierdo);
                if (actual.derecho != null) cola.queue(actual.derecho);
            }
            altura++;
        }
        return altura;
    }

    /**
     * Retorna la raíz del árbol.
     */
    public Nodo<T> getRaiz() {
        return raiz;
    }

    /**
     * Indica si el árbol está vacío.
     */
    public boolean isEmpty() {
        return raiz == null;
    }
}
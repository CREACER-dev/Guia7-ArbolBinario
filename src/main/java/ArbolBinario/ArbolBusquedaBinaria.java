package ArbolBinario;

import ColaEnlazada.Cola;

public class ArbolBusquedaBinaria<T extends Comparable<T>> {

    public record Result<T>(int level, Nodo<T> nodo) {

    }

    private Nodo<T> raiz;

    /**
     * Método constructor para la creación de un arbol binario vacío
     */
    public ArbolBusquedaBinaria() {
        this.raiz = null;
    }

    /**
     * Método constructor para la creación de un árbol binario con datos
     * iniciales
     *
     * @param dato Se ingresa el dato con el que se inicializa el arbol
     */
    public ArbolBusquedaBinaria(T dato) {
        raiz = new Nodo<>(dato);
    }

    /**
     * Método constructor para la creación de un árbol binario a partir de un
     * arreglo de datos T
     *
     * @param datos Arreglo de datos tipo T
     */
    public ArbolBusquedaBinaria(T[] datos) {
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
    public Nodo<T> search(T dato) {
        if (isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        return search(raiz, dato);
    }

    private Nodo<T> search(Nodo<T> nodo, T dato) {
        if (nodo != null) {
            if (dato.compareTo(nodo.dato) > 0) {
                return search(nodo.derecho, dato);
            } else if (dato.compareTo(nodo.dato) < 0) {
                return search(nodo.izquierdo, dato);
            } else {
                return nodo;
            }
        }
        return null;
    }

    /**
     * Método público para borrar nodos (datos) de un árbol binario
     *
     * @param dato Recibe como parámetro un dato del mismo tipo con el que fue
     * instanciado el árbol binario
     * @param tipoBusqueda Recibe un valor entero de acuerdo al tipo de busque
     * que se quiera implementar
     */
    public void delete(T dato, int tipoBusqueda) {

    }

    /**
     * Método público para recorrer el árbol binario en orden (Izquierda – Raiz
     * – Derecha)
     */
    public Cola<Nodo<T>> inOrden() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        inOrden(this.raiz, colaTemp);
        return colaTemp;
    }

    private void inOrden(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo.izquierdo != null) {
            inOrden(nodo.izquierdo, cola);
        }
        cola.queue(nodo);
        if (nodo.derecho != null) {
            inOrden(nodo.derecho, cola);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Raiz – Izquierda
     * – Derecha)
     */
    public Cola<Nodo<T>> preOrden() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        preOrden(this.raiz, colaTemp);
        return colaTemp;
    }

    private void preOrden(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        cola.queue(nodo);
        if (nodo.izquierdo != null) {
            preOrden(nodo.izquierdo, cola);
        }
        if (nodo.derecho != null) {
            preOrden(nodo.derecho, cola);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Izquierda –
     * Derecha – Raiz)
     */
    public Cola<Nodo<T>> postOrden() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        postOrden(this.raiz, colaTemp);
        return colaTemp;
    }

    private void postOrden(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo.izquierdo != null) {
            postOrden(nodo.izquierdo, cola);
        }
        if (nodo.derecho != null) {
            postOrden(nodo.derecho, cola);
        }
        cola.queue(nodo);
    }

    /**
     * Método público para recorrer un árbol binario por niveles, primero la
     * raiz y sus hijos
     *
     * @return Una cola
     */
    public Cola<Nodo<T>> levelOrder() {
        if (isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        Cola<Nodo<T>> recorrido = new Cola<>();
        Cola<Nodo<T>> pendiente = new Cola<>();
        levelOrder(raiz, recorrido, pendiente);
        return recorrido;
    }
    
    private void levelOrder(Nodo<T> nodo, Cola<Nodo<T>> recorrido, Cola<Nodo<T>> pendiente) {
        recorrido.queue(nodo);
        if (nodo.izquierdo!=null) {
            pendiente.queue(nodo.izquierdo);
        }
        if (nodo.derecho!=null) {
            pendiente.queue(nodo.derecho);
        }
        if (!pendiente.isEmpty()) {
            levelOrder(pendiente.dequeue().getDato(), recorrido, pendiente);
        }
    }

    /**
     * Método público para contar los nodos de un árbol binario
     */
    public int size() {
        int cantidadNodos = 0;
        cantidadNodos = inOrden().size();
        return cantidadNodos;
    }

    /**
     * Método público para consultar la altura del árbol binario
     */
    public int height() {
        int cantidadNiveles = 0;

        return cantidadNiveles;
    }

    /**
     * Método público para consultar la profundidad de un Nodo especifico
     * respecto a la raiz
     */
    public int depth(T dato) {
        if (isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        return depth(raiz, dato, 0);
    }

    private int depth(Nodo<T> nodo, T dato, int contador) {
        if (nodo != null) {
            if (dato.compareTo(nodo.dato) > 0) {
                contador++;
                return depth(nodo.derecho, dato, contador);
            } else if (dato.compareTo(nodo.dato) < 0) {
                contador++;
                return depth(nodo.izquierdo, dato, contador);
            } else {
                return contador;
            }
        }
        return 0;
    }

    /**
     * Método encargado de retornar el nodo raíz del arbol
     *
     * @return Nodo<T>
     */
    public Nodo<T> getRaiz() {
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

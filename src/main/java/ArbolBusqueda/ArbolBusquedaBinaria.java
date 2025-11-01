package ArbolBusqueda;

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
        insert(raiz, dato);
    }

    private Nodo<T> insert(Nodo<T> nodo, T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (nodo == null) {
            return nuevo;
        }
        if (dato.compareTo(nodo.dato) > 0) {
            nodo.derecho = insert(nodo.derecho, dato);
        } else {
            nodo.izquierdo = insert(nodo.izquierdo, dato);
        }
        return nodo;
    }

    /**
     * Método para insertar datos en orden InOrder
     *
     * @param dato
     */
    public void insertLevelOrder(T dato) {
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
    public boolean removeNode(T dato) {
        if (this.isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        Nodo<T> nodoRemove = search(dato);
        if (nodoRemove != null) {
            removeNode(nodoRemove);
            return true;
        }
        return false;
    }

    private void removeNode(Nodo<T> nodoRemove) {
        Nodo<T> nodoSucesor;
        if (nodoRemove.derecho != null) {
            nodoSucesor = sucesorDerecha(nodoRemove.derecho);
            T dato = nodoSucesor.dato;
            removeNode(nodoSucesor);
            nodoRemove.dato = dato;
        } else if (nodoRemove.derecho == null && nodoRemove.izquierdo != null) {
            nodoSucesor = sucesorIzquierda(nodoRemove.izquierdo);
            T dato = nodoSucesor.dato;
            removeNode(nodoSucesor);
            nodoRemove.dato = dato;
        } else { // es una hoja, buscar padre y borrar la referencia (hoja)
            Nodo<T> padre = findParent(raiz, nodoRemove);
            if (padre.derecho != null && padre.derecho == nodoRemove) {
                padre.derecho = null;
            } else if (padre.izquierdo != null && padre.izquierdo == nodoRemove) {
                padre.izquierdo = null;
            } else if (padre == nodoRemove) {
                raiz = null;
            }
        }
    }

    private Nodo<T> sucesorDerecha(Nodo<T> nodo) {
        Nodo<T> temp = nodo;
        if (nodo.izquierdo != null) {
            temp = sucesorDerecha(nodo.izquierdo);
        }
        return temp;
    }

    private Nodo<T> sucesorIzquierda(Nodo<T> nodo) {
        Nodo<T> temp = nodo;
        if (nodo.derecho != null) {
            temp = sucesorIzquierda(nodo.derecho);
        }
        return temp;
    }

    /**
     * Método públic para buscar el padre de un nodo, dado su dato. La búsqueda
     * se hace por niveles (anchura)
     *
     * @param dato Ingresar el dato del cuál se desea saber su padre
     * @return Retorna el nodo padre (referencia, no dato)
     */
    public Nodo<T> findParent(T dato) {
        if (isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        return findParent(raiz, dato);
    }

    private Nodo<T> findParent(Nodo<T> nodo, T dato) {
        Nodo<T> derecho = nodo.derecho;
        Nodo<T> izquierdo = nodo.izquierdo;
        if ((derecho != null && dato.compareTo(derecho.dato) == 0)
                || (izquierdo != null && dato.compareTo(izquierdo.dato) == 0)) {
            return nodo; // retorna el nodo actual, siendo este el padre
        }
        if (derecho != null && dato.compareTo(nodo.dato) > 0) {
            return findParent(derecho, dato); // retorna recurisvamente
        }
        if (izquierdo != null && dato.compareTo(nodo.dato) < 0) {
            return findParent(izquierdo, dato); // retorna recurisivamente
        }
        return null; // retorna null si no se cumple ninguna de las anteriores, en ese caso no existe el dato
    }

    public Nodo<T> findParent(Nodo<T> raiz, Nodo<T> findNodo) {
        Nodo<T> derecho = raiz.derecho;
        Nodo<T> izquierdo = raiz.izquierdo;
        if (raiz == findNodo) {
            return raiz;
        }
        if ((derecho != null && findNodo == derecho) || (izquierdo != null && findNodo == izquierdo)) {
            return raiz; // retorna el nodo actual, siendo este el padre
        }
        if (derecho != null && (findNodo.dato).compareTo(raiz.dato) > 0) {
            return findParent(derecho, findNodo); // retorna recurisvamente
        }
        if (izquierdo != null && (findNodo.dato).compareTo(raiz.dato) < 0) {
            return findParent(izquierdo, findNodo); // retorna recurisivamente
        }
        return null; // retorna null si no se cumple ninguna de las anteriores, en ese caso no existe el dato
    }

    /**
     * Método público para buscar y encontrar la posición de un Nodo en su nivel
     *
     * @return Retorna la posición del dato en su nivel
     */
    public int findPosNodo(T dato) {
        if (isEmpty()) {
            throw new RuntimeException("El arbol se encuentra vacío");
        }
        return findPosNodo(raiz, search(dato), 1);
    }

    public int findPosNodo(Nodo<T> raiz, Nodo<T> findNodo, int pos) {
        T datoRaiz = raiz.dato;
        T datoFindNodo = findNodo.dato;
        if (raiz == findNodo) {
            return pos;
        }
        if (datoFindNodo.compareTo(datoRaiz) > 0) {
            return findPosNodo(raiz.derecho, findNodo, pos * 2);
        }
        if (datoFindNodo.compareTo(datoRaiz) < 0) {
            return findPosNodo(raiz.izquierdo, findNodo, pos * 2 - 1);
        }
        return pos;
    }

    /*
    public int findPosNodo(T dato) {
    Nodo<T> nodo = search(dato);
    if (nodo == null) throw new RuntimeException("Nodo no encontrado");
    int nivel = depth(dato);
    return findPosNodo(raiz, dato, 1, nivel); // posición base = 1
}

private int findPosNodo(Nodo<T> raiz, T dato, int pos, int nivelRestante) {
    if (raiz == null) return -1;
    if (raiz.dato.equals(dato)) return pos;

    if (dato.compareTo(raiz.dato) < 0) {
        // va a la izquierda → posición = pos * 2 - 1
        return findPosNodo(raiz.izquierdo, dato, pos * 2 - 1, nivelRestante - 1);
    } else {
        // va a la derecha → posición = pos * 2
        return findPosNodo(raiz.derecho, dato, pos * 2, nivelRestante - 1);
    }
}
     */
    /**
     * Método público para recorrer el árbol binario en orden (Izquierda – Raiz
     * – Derecha)
     */
    public Cola<Nodo<T>> inOrder() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        inOrder(this.raiz, colaTemp);
        return colaTemp;
    }

    private void inOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo.izquierdo != null) {
            inOrder(nodo.izquierdo, cola);
        }
        cola.queue(nodo);
        if (nodo.derecho != null) {
            inOrder(nodo.derecho, cola);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Raiz – Izquierda
     * – Derecha)
     */
    public Cola<Nodo<T>> preOrder() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        preOrder(this.raiz, colaTemp);
        return colaTemp;
    }

    private void preOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        cola.queue(nodo);
        if (nodo.izquierdo != null) {
            preOrder(nodo.izquierdo, cola);
        }
        if (nodo.derecho != null) {
            preOrder(nodo.derecho, cola);
        }
    }

    /**
     * Método público para recorrer el árbol binario en orden (Izquierda –
     * Derecha – Raiz)
     */
    public Cola<Nodo<T>> postOrder() {
        Cola<Nodo<T>> colaTemp = new Cola<>();
        postOrder(this.raiz, colaTemp);
        return colaTemp;
    }

    private void postOrder(Nodo<T> nodo, Cola<Nodo<T>> cola) {
        if (nodo.izquierdo != null) {
            postOrder(nodo.izquierdo, cola);
        }
        if (nodo.derecho != null) {
            postOrder(nodo.derecho, cola);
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
        if (nodo.izquierdo != null) {
            pendiente.queue(nodo.izquierdo);
        }
        if (nodo.derecho != null) {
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
        cantidadNodos = inOrder().size();
        return cantidadNodos;
    }

    /**
     * Método público para consultar la altura del árbol binario
     */
    public int height() {
        int cantidadNiveles = 0;
        Cola<Nodo<T>> inOrder = inOrder();
        while (!inOrder.isEmpty()) {
            Nodo<T> nodo = inOrder.dequeue().getDato();
            if (depth(nodo.dato) > cantidadNiveles) {
                cantidadNiveles = depth(nodo.dato);
            }
        }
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

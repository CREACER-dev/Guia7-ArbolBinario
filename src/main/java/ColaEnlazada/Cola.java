package ColaEnlazada;

/**
 * Clase Cola, para instanciar colas.
 * La clase esta implementada con listas simplemente enlazadas
 * Clase generica.
 *
 * @author Cristian Lopez
 * @param <T>
 */
public class Cola<T> {

    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamanio;

    /**
     * Metodo constructor encargado de crear un instancia de cola sin datos. No
     * recibe ni retorna parametros.
     */
    public Cola() {
        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    /**
     * Metodo constructor encargado de crear una instancia de cola si se ingresa
     * como parametro un dato de tipo T
     *
     * @param dato Recibe como parametro un dato tipo T.
     */
    public Cola(T dato) {
        primero = ultimo = new Nodo<>(dato);
        tamanio++;
    }
    
    /**
     * Método para cargar varios datos a la vez
     * @param datos Recibe un arreglo de datos tipo T
     */
    public Cola(T[] datos) {
        this();
        for (T dato : datos) {
            this.queue(dato);
        }
    }

    /**
     * Metodo constructo encargado de crear una instancia de cola si se ingresa
     * como parametro un dato tipo Cola Se entiende que se quiere crear una
     * copia de una cola ya existente
     *
     * @param cola Parametro tipo cola.
     */
    public Cola(Cola cola) {

    }

    /**
     * Metodo publico encargado de agregar elementos a la cola.
     * Aumenta el tamanio de la cola conforme se vaya agregando elementos.
     * @param dato Recibe el dato del tipo con el que se instancio.
     */
    public void queue(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (!this.isEmpty()) {
            ultimo.refSiguiente = nuevo;
            ultimo = nuevo;
        } else {
            primero = ultimo = nuevo;
        }
        tamanio++;
    }

    public Nodo<T> dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía.");
        }
        Nodo<T> eliminado = primero;
        primero = eliminado.refSiguiente;
        if (this.isEmpty()) {
          ultimo = null;  
        }
        tamanio --;
        return eliminado;
    }

    public Nodo<T> peek() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía.");
        }
        return primero;
    }
    
    public void clean(){
        primero = null;
    }

    public int size() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía.");
        }
        return tamanio;
    }

    public boolean isEmpty() {
        return (primero == null);
    }
}
package ArbolBinario;

public class ArbolBinario<T> {

    Nodo raiz;

    /**
     * Método constructor para la creación de un arbol binario vacío
     */
    public ArbolBinario() {
        this.raiz = null;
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
     * Método público para la insersión de información en el arbol instanciado
     * (creado)
     *
     * @param dato Recibe como parámetro un dato del mismo tipo con el que fue
     * instanciado el árbol
     */
    public void insert(T dato) {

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
     * Método público para recorrer el árbol binario en orden (Root – Left – Right)
     */
    public void preOrden() {

    }

    /**
     * Método público para recorrer el árbol binario en orden (Left – Root – Right)
     */
    public void inOrden() {

    }

    /**
     * Método público para recorrer el árbol binario en orden (Left – Right – Root)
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
        if (raiz == null) {
            throw new RuntimeException("El árbol binario está vacío");
        }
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

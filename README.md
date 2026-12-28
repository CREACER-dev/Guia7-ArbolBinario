# Guía 7 · Árboles binarios

Dos árboles binarios genéricos, escritos desde cero, con una interfaz en Java Swing que los dibuja. Curso Estructura de Datos, tercer semestre de Ingeniería de Software, Universidad Manuela Beltrán (2025).

## Qué contiene

**Árbol binario de búsqueda** (`ArbolBusqueda/ArbolBusquedaBinaria.java`, de tipo `T extends Comparable<T>`)

- `insert`, `search` y `removeNode`. Al eliminar, el nodo toma el dato de su sucesor (el menor del subárbol derecho) o, si no tiene subárbol derecho, el del mayor del izquierdo.
- Recorridos `inOrder`, `preOrder`, `postOrder` y `levelOrder`.
- `size`, `height`, `depth` (nivel de un dato), `findParent` e `isEmpty`.

**Árbol binario completo** (`ArbolCompleto/ArbolBinarioCompleto.java`)

- `insert` llena el árbol por niveles, de izquierda a derecha, sin comparar valores.
- `removeNode` pasa el dato del último nodo al nodo eliminado, para que el árbol siga siendo completo.
- Los mismos cuatro recorridos, `size`, `height` e `isEmpty`.

**Cola enlazada** (`ColaEnlazada/Cola.java`): la cola propia (`queue`, `dequeue`, `peek`, `size`, `isEmpty`) que usan la inserción por niveles y los recorridos.

**Interfaz** (`FrontEnd`): `Front` es el panel de control y `Board` el tablero donde `ArbolBusquedaPrint` y `ArbolCompletoPrint` dibujan los nodos y las líneas entre padres e hijos. El árbol de búsqueda trabaja con números enteros y el árbol completo con letras.

## Qué se puede hacer desde la ventana

| Árbol de búsqueda (enteros) | Árbol completo (letras) |
|---|---|
| Insertar, buscar y borrar un dato | Insertar y borrar un dato |
| Altura del árbol y nivel de un número | Altura del árbol |
| Recorridos en inorden, preorden, postorden y por niveles | Los mismos cuatro recorridos |
| Graficar el árbol | Graficar el árbol |

## Cómo ejecutarlo

Requiere JDK 23 o posterior y Maven.

```bash
mvn compile exec:java -Dexec.mainClass=FrontEnd.Front
```

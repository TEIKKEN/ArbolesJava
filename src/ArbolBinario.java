// Clase que contiene toda la lógica del árbol
public class ArbolBinario {

    Nodo raiz; // Nodo principal del árbol

    // Método para insertar un valor en el árbol
    public Nodo insertar(Nodo raiz, int valor) {

        // Si la raíz es null, significa que el árbol está vacío
        // o llegamos a una posición libre → creamos un nodo nuevo
        if (raiz == null) {
            return new Nodo(valor);
        }

        // Si el valor es menor que el nodo actual → va a la izquierda
        if (valor < raiz.valor) {
            raiz.izquierdo = insertar(raiz.izquierdo, valor);
        }
        // Si es mayor o igual → va a la derecha
        else {
            raiz.derecho = insertar(raiz.derecho, valor);
        }

        // Retornamos la raíz para mantener la estructura del árbol
        return raiz;
    }

    // Recorrido INORDEN: izquierda → raíz → derecha
    public void inorden(Nodo raiz) {

        // Verificamos que el nodo no sea null
        if (raiz != null) {

            // Primero recorremos el subárbol izquierdo
            inorden(raiz.izquierdo);

            // Luego mostramos el valor del nodo actual
            System.out.print(raiz.valor + " ");

            // Finalmente recorremos el subárbol derecho
            inorden(raiz.derecho);
        }
    }

    // Método para buscar un valor en el árbol
    public boolean buscar(Nodo raiz, int valor) {

        // Si llegamos a null, el valor no existe
        if (raiz == null) {
            return false;
        }

        // Si encontramos el valor, retornamos true
        if (raiz.valor == valor) {
            return true;
        }

        // Si el valor es menor, buscamos en el lado izquierdo
        if (valor < raiz.valor) {
            return buscar(raiz.izquierdo, valor);
        }
        // Si es mayor, buscamos en el lado derecho
        else {
            return buscar(raiz.derecho, valor);
        }
    }
}
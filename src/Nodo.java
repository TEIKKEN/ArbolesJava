// Clase que representa cada nodo del árbol binario
public class Nodo {

    int valor;            // Dato que almacena el nodo
    Nodo izquierdo;       // Referencia al hijo izquierdo
    Nodo derecho;         // Referencia al hijo derecho

    // Constructor: se ejecuta al crear un nuevo nodo
    public Nodo(int valor) {
        this.valor = valor;   // Asignamos el valor recibido
        izquierdo = null;     // Inicialmente no tiene hijos
        derecho = null;
    }
}
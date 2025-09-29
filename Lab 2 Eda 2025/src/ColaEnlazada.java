public class ColaEnlazada<T> {
    //  primer nodo
    Nodo<T> inicio;
    // Agregar al final (retorna true)
    public boolean add(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo<T> actual = inicio;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }return true;
    }
    // Sacar el primero (si está vacía, retorna null)
    public T poll() {
        if (inicio == null) {
            return null;
        }
        T valor = inicio.getValor();
        inicio = inicio.getSiguiente();
        return valor;}
    // retorna el elemento del frente sin eliminarlo
    public T peek() {
        if (inicio == null) {
            return null;
        }
        return inicio.getValor();
    }
    // ve si la pila esta vacia
    public boolean isEmpty() {
        return inicio == null;
    }
}


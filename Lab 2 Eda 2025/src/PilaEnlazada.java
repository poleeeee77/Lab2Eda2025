public class PilaEnlazada<T> {
    Nodo<T> tope; // nodo de arriba

    // Agregar un elemento al tope de la pila
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
    }
    // Elimina y retorna el elemento del tope de la pila
    public T pop() {
        if (tope == null) {
            return null;}
        T valor = tope.getValor();
        tope = tope.getSiguiente();
        return valor;
    }
    // retorna el elemento del tope sin eliminarlo
    public T peek() {
        if (tope == null) {
            return null;
        }
        return tope.getValor();
    }
    // Revisar si está vacía
    public boolean isEmpty() {
        return tope == null;
    }
    // Contar los elementos(agregado para la clase alerta)
    public int size() {
        int c = 0;
        Nodo<T> actual = tope;
        while (actual != null) {
            c++;
            actual = actual.getSiguiente();
        }
        return c;
    }
    // Mostrar la pila en texto
    public String toString() {
        String txt = "[TOP]";
        Nodo<T> actual = tope;
        while (actual != null) {
            txt += " -> " + actual.getValor();
            actual = actual.getSiguiente();
        }
        return txt;
    }
}

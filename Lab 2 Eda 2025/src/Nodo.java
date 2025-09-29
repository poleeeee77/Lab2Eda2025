public class Nodo<T> {
    private T valor;
    private Nodo<T> siguiente;

    // Constructor crea un nodo vacío
    public Nodo() {
        this.valor = null;
        this.siguiente = null;
    }

    // Constructor nodo solo con  especifico
    public Nodo(T valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    // Constructor nodo con valor especifico y nodo siguiente
    public Nodo(T valor, Nodo<T> siguiente) {
        this.valor = valor;
        this.siguiente = siguiente;
    }
    //obtiene el valor almacenado en el nodo
    public T getValor() { return valor; }
    //establece el valor del nodo
    public void setValor(T valor) { this.valor = valor; }
    //obtiene el nodo siguiente
    public Nodo<T> getSiguiente() { return siguiente; }
    //establece el nodo siguiente
    public void setSiguiente(Nodo<T> siguiente) { this.siguiente = siguiente; }
}

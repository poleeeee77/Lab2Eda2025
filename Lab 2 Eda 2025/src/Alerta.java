public class Alerta {
    String nombre;
    double probFallo;
    int limiteAlertas;
    //constructor
    public Alerta(String name, double probFallo) {
        this.nombre = name;
        this.probFallo = probFallo;
        this.limiteAlertas = 0;
    }
    // Procesa la alerta. Si no falla, crea otra y sigue.
    public boolean procesarLlamada(PilaEnlazada<Alerta> pila, int limite) {

        // Si se llegó al límite, se considera éxito
        if (pila.size() >= limite) {
            return true;
        }
// Aleatorio para decidir si falla
        double numero = Main.random.nextDouble();
        if (numero < probFallo) {
            return false; // falló
        }
// Si no falla, crear una nueva alerta y continuar
        String id = "Alerta-Secundaria-Nivel-" + pila.size();
        Alerta nueva = new Alerta(id, probFallo);
        pila.push(nueva);
        return nueva.procesarLlamada(pila, limite);
    }
    // Para imprimir el nombre
    public String toString() {
        return nombre;
    }
}
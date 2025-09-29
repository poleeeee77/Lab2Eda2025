import java.util.Random;
public class Main {
    static long semilla = 42;
    static double probFallo = 0.15;
    static int numAlertas = 10;
    static int limiteRecursion = 15;

    public static Random random = new Random(semilla);
    static ColaEnlazada<Alerta> cola = new ColaEnlazada<>();

    // Crear alertas y las pone en la cola
    public static void generarAlertas(int numAlertas) {
        for (int i = 0; i < numAlertas; i++) {
            cola.add(new Alerta("Alerta " + i, probFallo));
        }
    }
    // Tomar cada alerta y las vacia
    public static void iniciarSimulacion() {
        while (!cola.isEmpty()) {
            PilaEnlazada<Alerta> pila = new PilaEnlazada<>();
            Alerta actual = cola.poll();
            System.out.println("--Cascada para--" + actual.nombre + " ---");
            pila.push(actual);
            boolean limite = actual.procesarLlamada(pila, limiteRecursion);
            if (limite) {
                System.out.println("Exito");
            } else {
                System.out.println("Fallo");
                System.out.println("Stack Trace:");
                System.out.println(pila.toString());
            }
        }
    }
    // Medir experimento
    static long medirCorrida() {
        // reiniciar estado para que la corrida sea limpia
        random = new java.util.Random(semilla);
        cola = new ColaEnlazada<>();
        generarAlertas(numAlertas);

        long t0 = System.nanoTime();
        iniciarSimulacion();
        long t1 = System.nanoTime();

        return (t1 - t0) / 1_000_000L;
    }
    // experimento 1
    static void experimentoProbFallo() {
        // configura lo fijo
        numAlertas = 10;
        limiteRecursion = 15;

        double[] probs = {0.10, 0.30, 0.50, 0.70, 0.90};

        System.out.println("probFallo,tiempo_ms");
        for (double pf : probs) {
            probFallo = pf;
            long ms = medirCorrida();
            System.out.println(pf + "," + ms);
        }
    }
    // experimento 2
    static void experimentoLimite() {
        // configura lo fijo
        numAlertas = 10;
        probFallo = 0.10;

        int[] limites = {5, 10, 15, 20, 30};

        System.out.println("limiteRecursion,tiempo_ms");
        for (int lim : limites) {
            limiteRecursion = lim;
            long ms = medirCorrida();
            System.out.println(lim + "," + ms);
        }
    }
    public static void main(String[] args) {
        semilla = 42;

        System.out.println("== EXPERIMENTO 1: probFallo ==");
        experimentoProbFallo();

        System.out.println("\n== EXPERIMENTO 2: limiteRecursion ==");
        experimentoLimite();
    }





























}









public class Ejercicio5 {
    public static void main(String[] args) {
        // Ejercicio 5: cola de impresión
        Cola cola = new Cola();

        // Se mandan a imprimir 3 trabajos
        cola.enqueque("11");
        cola.enqueque("12");
        cola.enqueque("13");

        // La impresora imprime 2 trabajos
        System.out.println("Imprimiendo trabajo: " + cola.dequeue());   // 11
        System.out.println("Imprimiendo trabajo: " + cola.dequeue());   // 12

        // Queda el 13 en espera
        System.out.println("Sigue el trabajo: " + cola.peek());          // 13
    }
}

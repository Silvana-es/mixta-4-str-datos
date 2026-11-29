public class Ejercicio4 {
    public static void main(String[] args) {
        // Ejercicio 4: turnos en ventanilla con la Cola (la de String, tal cual)
        Cola cola = new Cola();

        // Llegan 3 personas
        cola.enqueque("101");
        cola.enqueque("102");
        cola.enqueque("103");

        // Se atiende al primero
        String atendido = cola.dequeue();
        System.out.println("Se atendió el turno: " + atendido);   // 101

        // Llega otro
        cola.enqueque("104");

        // getfirst() muestra el primero de la fila (el que sigue)
        // peek() de esta Cola muestra el último que se formó
        System.out.println("Sigue el turno: " + cola.getfirst());          // 102
        System.out.println("El último formado es el: " + cola.peek());     // 104
    }
}

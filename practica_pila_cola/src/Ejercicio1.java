public class Ejercicio1 {
    public static void main(String[] args) {
        // Ejercicio 1: invertir números con la Pila (la de int, tal cual)
        Pila pila = new Pila();

        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);

        // Sacamos todos con pop mientras la pila no esté vacía
        while (!pila.isEmpty()) {
            System.out.print(pila.pop() + " ");
        }
        System.out.println();   // Salida: 4 3 2 1
    }
}

public class Ejercicio2 {
    public static void main(String[] args) {
        // Ejercicio 2: buscar un elemento
        System.out.println("EJERCICIO 2: BUSCAR UN ELEMENTO");
        ListasEnlazadas lista = new ListasEnlazadas();
        lista.insertAtStart(30);
        lista.insertAtStart(20);
        lista.insertAtStart(10);
        lista.insertAtlast(40);  // la lista queda: 10, 20, 30, 40
        lista.showList();
        // el operador ternario muestra "si esta" o "no esta" según lo que regrese buscar
        System.out.println("El 30 " + (lista.buscar(30) ? "si esta" : "no esta"));
        System.out.println("El 99 " + (lista.buscar(99) ? "si esta" : "no esta"));
    }
}

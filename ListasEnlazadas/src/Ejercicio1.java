public class Ejercicio1 {
    public static void main(String[] args) {
        // Ejercicio 1: contar nodos
        System.out.println("EJERCICIO 1: CONTAR NODOS");
        ListasEnlazadas lista = new ListasEnlazadas();
        lista.insertAtlast(7);
        lista.insertAtlast(14);
        lista.insertAtlast(21);
        lista.insertAtlast(28);
        lista.insertAtlast(35);
        lista.showList();
        System.out.println("Total de nodos: " + lista.contar()); // 5
    }
}

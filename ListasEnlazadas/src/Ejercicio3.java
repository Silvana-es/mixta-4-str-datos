public class Ejercicio3 {
    public static void main(String[] args) {
        // Ejercicio 3: el dato mayor
        System.out.println("EJERCICIO 3: EL DATO MAYOR");
        ListasEnlazadas lista = new ListasEnlazadas();
        lista.insertAtlast(25);
        lista.insertAtlast(60);
        lista.insertAtlast(15);
        lista.insertAtlast(40);
        lista.showList();
        System.out.println("El mayor es: " + lista.mayor()); // 60
    }
}

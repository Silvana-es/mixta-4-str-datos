public class Reto {

    // Recorre el texto letra por letra: '(' entra con push, ')' saca con pop
    public static boolean balanceado(String texto) {
        PilaChar pila = new PilaChar();

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == '(') {
                pila.push(letra);
            } else if (letra == ')') {
                // Si no hay nada que sacar, sobra un ')' -> ya no está balanceado
                if (pila.isEmpty()) {
                    return false;
                }
                pila.pop();
            }
        }
        // Balanceado solo si al final la pila quedó vacía
        return pila.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("(()) -> " + (balanceado("(())") ? "balanceado" : "NO balanceado"));
        System.out.println("(() -> " + (balanceado("(()") ? "balanceado" : "NO balanceado"));
    }
}

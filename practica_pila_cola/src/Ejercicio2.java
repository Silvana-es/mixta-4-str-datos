public class Ejercicio2 {
    public static void main(String[] args) {
        // Ejercicio 2: invertir una palabra con PilaChar
        PilaChar pila = new PilaChar();

        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        // Vamos pegando cada letra que sale con pop
        String invertida = "";
        while (!pila.isEmpty()) {
            invertida += pila.pop();
        }
        System.out.println(invertida);   // Salida: AVAJ
    }
}

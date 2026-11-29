public class Ejercicio3 {
    public static void main(String[] args) {
        // Ejercicio 3: botón "atrás" del navegador con PilaString
        PilaString historial = new PilaString();

        // Visitamos 3 páginas
        historial.push("Inicio");
        historial.push("Google");
        historial.push("YouTube");
        System.out.println("Página actual: " + historial.peek());

        // Primer "atrás": sale YouTube
        String salio = historial.pop();
        System.out.println("Atrás -> salió " + salio + ", quedaste en: " + historial.peek());

        // Segundo "atrás": sale Google
        salio = historial.pop();
        System.out.println("Atrás -> salió " + salio + ", quedaste en: " + historial.peek());
    }
}

public class ListasEnlazadas {
    public Node head; // primer nodo de la lista (null si está vacía)

    // Constructor: crea una lista vacía
    public ListasEnlazadas(){
        head = null;
    }

    // Inserta un nodo al inicio de la lista
    public void insertAtStart(int data){
        Node newNode = new Node(data);
        newNode.next = head; // el nuevo nodo apunta al antiguo primero
        this.head = newNode; // el nuevo nodo pasa a ser el primero
    }

    // Recorre la lista e imprime el dato de cada nodo
    public void showList(){
        Node aux = this.head; // auxiliar para recorrer sin perder head

        while(aux != null){
            System.out.println(aux.data + "");
            aux = aux.next; // avanza al siguiente nodo
        }
        System.out.println("");
    }

    // Inserta un nodo al final de la lista
    public void insertAtlast(int data){
        Node newNode = new Node(data);

        if (head == null){
            // lista vacía: el nuevo nodo es el primero
            head = newNode;
        } else {
            Node aux = head;

            // recorre hasta llegar al último nodo (el que no tiene siguiente)
            while (aux.next != null){
                aux = aux.next;
            }
            aux.next = newNode; // el último nodo apunta al nuevo
        }
    }

    // Ejercicio 1: cuenta los nodos recorriendo la lista
    public int contar(){
        int total = 0;
        Node aux = this.head;

        while(aux != null){
            total++;        // suma uno por cada nodo visitado
            aux = aux.next;
        }
        return total;
    }

    // Ejercicio 2: regresa true si el dato está en la lista, false si no
    public boolean buscar(int dato){
        Node aux = this.head;

        while(aux != null){
            if(aux.data == dato){
                return true; // lo encontró, ya no sigue buscando
            }
            aux = aux.next;
        }
        return false; // recorrió toda la lista y no lo encontró
    }

    // Ejercicio 3: regresa el dato más grande (la lista no debe estar vacía)
    public int mayor(){
        Node aux = this.head;
        int max = aux.data; // empieza suponiendo que el primero es el mayor

        while(aux != null){
            if(aux.data > max){
                max = aux.data; // actualiza el máximo si encuentra uno mayor
            }
            aux = aux.next;
        }
        return max;
    }
}
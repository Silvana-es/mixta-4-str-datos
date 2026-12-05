public class Node {
    public int data;   // dato que guarda el nodo
    public Node next;  // referencia al siguiente nodo (null si es el último)

    // Constructor: guarda el dato y deja el siguiente en null
    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
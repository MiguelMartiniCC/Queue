package Queue;

public class Main {
    public static void main(String[] args) {
        Queue fila = new Queue();

        Node n1 = new Node("primeiro");
        Node n2 = new Node("segundo");
        Node n3 = new Node("terceiro");

        fila.insert(n1);
        fila.insert(n2);
        fila.insert(n3);
        fila.showQueue();
        System.out.println("======");
        fila.dequeue();
        fila.dequeue();
        fila.showQueue();
    }
}

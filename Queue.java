package Queue;

public class Queue {
    private Node head;
    private Node tail;

    public boolean isEmpty(){
        return this.head == null;
    }

    public void insert(Node newQueue){
        newQueue.setProx(null);

        if(isEmpty()){
            this.head = newQueue;
            this.tail = newQueue;
        }else{
            tail.setProx(newQueue);
            this.tail = newQueue;
        }
    }

    public void dequeue(){
        if(isEmpty()){
            System.out.println("Fila esta vazia");
            return;
        }
        this.head = this.head.getProx();
        if(this.head == null){
            this.tail = null;
        }
    }

    public void showQueue(){
        if (isEmpty()){
            System.out.println("A fila esta vazia");
            return;
        }else{
            Node aux = this.head;

            System.out.println("Sua fila: ");
            while(aux != null){
                System.out.println("- " + aux.getContent());
                aux = aux.getProx();
            }
        }
        System.out.println("Primeiro elemento da fila: " + this.head.getContent() + "\nÚltimo elemento da fila: "+ this.tail.getContent());
    }
}

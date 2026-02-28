package Queue;

public class Node {
    private String content;
    private Node prox;

    public Node (){
        this.prox = null;
        this.content = null;
    }
    public Node (String content){
        this.prox = null;
        this.content = content;
    }


    public Node getProx() {
        return prox;
    }

    public void setProx(Node prox) {
        this.prox = prox;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}

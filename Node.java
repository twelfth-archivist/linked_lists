public class Node<T> {
    private T data;
    private Node<T> next;
    public Node(T nodeData){
        data = nodeData;
        next = null;
    }
    public T getData() {
        return data;
    }
    public Node<T> getNext(){
        return next;
    }
    public void setData(T uData){
        data = uData;
    }
    public void setNext(Node uNext){
        next = uNext;
    }
}

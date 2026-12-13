public class NodeD<T> {
    private T data;
    private NodeD<T> next;
    private NodeD<T> prev;
    public NodeD(T nodeData){
        data = nodeData;
        next = null;
        prev = null;
    }
    public T getData() {
        return data;
    }
    public NodeD<T> getNext(){
        return next;
    }
    public void setData(T uData){
        data = uData;
    }
    public void setNext(NodeD uNext){
        next = uNext;
    }
    public NodeD<T> getPrev(){
      return prev;
    }
    public void setPrev(NodeD uPrev){
      prev = uPrev;
    }
}

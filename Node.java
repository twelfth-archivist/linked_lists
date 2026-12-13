public class NodeS<T> {
    private T data;
    private NodeS<T> next;
    public NodeS(T nodeData){
        data = nodeData;
        next = null;
    }
    public T getData() {
        return data;
    }
    public NodeS<T> getNext(){
        return next;
    }
    public void setData(T uData){
        data = uData;
    }
    public void setNext(NodeS uNext){
        next = uNext;
    }
}

public class myLLNodeSingly<T> {
    private T data;
    private myLLNodeSingly<T> next;
    public myLLNodeSingly(T nodeData, myLLNodeSingly<T> nextNode){
        data = nodeData;
        next = nextNode;
    }
    public T getData() {
        return data;
    }
    public myLLNodeSingly<T> getNext(){
        return next;
    }
    public void setData(T newData){
        data = newData;
    }
    public void setNext(myLLNodeSingly newNext){
        next = newNext;
    }
}

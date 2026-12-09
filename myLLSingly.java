public class myLLSingly<T> {
    private myLLNodeSingly<T> head;
    public void removeFirst(){
        head = head.getNext();
    }
    public void removeLast(){
        myLLNodeSingly<T> currentNode = head;
        while(!(currentNode.getNext().equals(null))){
            currentNode = currentNode.getNext();
        }
    }
    public void remove(int index){

    }
    public void remove(T val){

    }
    public void addFirst(T val){
        myLLNodeSingly<T> addition = new myLLNodeSingly<T>(val, head);
        head = addition;
    }
    public void addLast(T val){
        myLLNodeSingly<T> addition = new myLLNodeSingly<T>(val, null);
        myLLNodeSingly<T> currentNode = head;
        while(!(currentNode.getNext().equals(null))){
            currentNode = currentNode.getNext();
        }
        currentNode.setNext(addition);
    }
    public void add(int ind, T val){

    }
    public void set(int ind, T val){
        myLLNodeSingly<T> currentNode = head;
        int index = 0;
        while(!(currentNode.getNext().equals(null))){
            if(index == ind){
                currentNode.setData(val);
                return;
            }
            currentNode = currentNode.getNext();
            index++;
        }
    }
    public T get(int ind){
        myLLNodeSingly<T> currentNode = head;
        int index = 0;
        while(!(currentNode.getNext().equals(null))){
            if(index == ind){
                return currentNode.getData();
            }
            currentNode = currentNode.getNext();
            index++;
        }
        return null;
    }
    public int getIndex(T val){
        myLLNodeSingly<T> currentNode = head;
        int index = 0;
        while(!(currentNode.getNext().equals(null))){
            if(currentNode.getData().equals(val)){
                return index;
            }
            currentNode = currentNode.getNext();
            index++;
        }
        return -1;
    }
}

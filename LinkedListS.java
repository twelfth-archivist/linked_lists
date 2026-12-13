public class LinkedListS<T> {
    private NodeS<T> head;
    public void removeFirst(){
        head = head.getNext();
    }
    public void removeLast(){
        NodeS<T> current = head;
        while(!(current.getNext().getNext().equals(null))){
            current = current.getNext();
        }
        current.setNext(null);
    }
    public void remove(int index){
        NodeS<T> current = head;
        int i = 0;
        while(i + 1 != index){
            current = current.getNext();
            i++;
        }
        current.setNext(current.getNext().getNext());
    }
    public void remove(T value){
        NodeS<T> current = head.getNext();
        NodeS<T> previous = head;
        while(!(current.getNext().equals(null)) && !(current.getData().equals(value))){
            current = current.getNext();
            previous = previous.getNext();
        }
        previous.setNext(current.getNext());
    }
    public void addFirst(T value){
        NodeS<T> add = new Node<T>(value);
        add.setNext(head);
        head = add;
    }
    public void addLast(T value){
        NodeS<T> add = new Node<T>(value);
        NodeS<T> current = head;
        while(!(current.getNext().equals(null))){
            current = current.getNext();
        }
        current.setNext(add);
    }
    public void add(int index, T value){
        NodeS<T> current = head.getNext();
        NodeS<T> previous = head;
        while(i != index){
            current = current.getNext();
            previous.getNext();
            i++;
        }
        NodeS<T> add = new Node<T>(value);
        add.setNext(current);
        previous.setNext(add);
    }
    public void set(int index, T value){
        NodeS<T> current = head;
        int i = 0;
        while(!(current.getNext().equals(null))){
            if(i == index){
                current.setData(value);
                return;
            }
            current = current.getNext();
            i++;
        }
    }
    public T get(int index){
        NodeS<T> current = head;
        int i = 0;
        while(!(current.getNext().equals(null))){
            if(i == index){
                return current.getData();
            }
            current = current.getNext();
            i++;
        }
        return null;
    }
    public int getIndex(T value){
        NodeS<T> current = head;
        int i = 0;
        while(!(current.getNext().equals(null))){
            if(current.getData().equals(value)){
                return i;
            }
            current = current.getNext();
            i++;
        }
        return -1;
    }
}

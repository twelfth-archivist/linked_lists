public class LinkedListD<T> {
  private NodeD<T> head;
  private NodeD<T> tail;
  public void removeFirst(){
        head = head.getNext();
        head.setPrev(null);
    }
    public void removeLast(){
        tail = tail.getPrev();
        tail.setNext(null);
    }
    public void remove(int index){
        NodeD<T> current = head;
        int i = 0;
        while(i + 1 != index){
            current = current.getNext();
            i++;
        }
        current.getPrev().setNext(current.getNext());
        current.getNext().setPrev(current.getPrev());
    }
    public void remove(T value){
        NodeD<T> current = head.getNext();
        while(!(current.getNext().equals(null)) && !(current.getData().equals(value))){
            current = current.getNext();
        }
        current.getPrev().setNext(current.getNext());
        current.getNext().setPrev(current.getPrev());
    }
    public void addFirst(T value){
        NodeD<T> add = new NodeD<T>(value);
        add.setNext(head);
        head.setPrev(add);
        head = add;
    }
    public void addLast(T value){
        NodeD<T> add = new NodeD<T>(value);
        add.setPrev(tail);
        tail.setNext(add);
        tail = add;
    }
    public void add(int index, T value){
        NodeD<T> current = head.getNext();
        while(i != index){
            current = current.getNext();
            i++;
        }
        NodeD<T> add = new Node<T>(value);
        current.getPrev().setNext(add);
        add.setPrev(current.getPrev());
        current.setPrev(add);
        add.setNext(current);
    }
    public void set(int index, T value){
        NodeD<T> current = head;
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
        NodeD<T> current = head;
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
        NodeD<T> current = head;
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

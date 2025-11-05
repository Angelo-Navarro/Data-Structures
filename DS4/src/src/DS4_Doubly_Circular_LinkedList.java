public class DS4_Doubly_Circular_LinkedList<T> implements DS4_Doubly_Circular_LinkedList_Interface<T>{
    private DS4_Doubly_Circular_LinkedList_Node<T> first;
    private DS4_Doubly_Circular_LinkedList_Node<T> last;
    private int size = 0;

    public DS4_Doubly_Circular_LinkedList () {
        first = null;
        last = null;
        size = 0;
    }
    public DS4_Doubly_Circular_LinkedList (java.lang.Object yes){
        DS4_Doubly_Circular_LinkedList_Node<T> yesyesyes = new DS4_Doubly_Circular_LinkedList_Node<>(null);
        yesyesyes.setData((T)yes);
        first = yesyesyes;
        last = yesyesyes;
        yesyesyes.setNext(yesyesyes);
        yesyesyes.setPrev(yesyesyes);
        size =1;
    }


    @Override
    public DS4_Doubly_Circular_LinkedList_Node getFirstNode() {
        return first;
    }

    @Override
    public DS4_Doubly_Circular_LinkedList_Node getLastNode() {
        return last;
    }

    @Override
    public T getFirst() {
        return first.getData();
    }

    @Override
    public T getLast() {
        if (size == 1)
            return first.getData();
        return last.getData();
    }

    @Override
    public T removeFirst() {
        if (isEmpty())
            return null;
        if (size == 1) {
            T data = first.getData();
            first = last = null;
            size--;
            return data;
        } else {
            T data = first.getData();
            first = first.getNext();
            first.setPrev(last);
            last.setNext(first);
            size--;
            return data;
        }
    }

    @Override
    public T removeLast() {
        java.lang.Object stuff = last.getData();
        if (isEmpty())
            return null;

        if (size == 1){
            stuff = first.getData();
            first = null;
            last = null;
            size--;
            return (T)stuff;
        }
        last = last.getPrev();
        last.setNext(first);
        first.setPrev(last);
        size--;
        return (T)stuff;
    }

    @Override
    public void addFirst(java.lang.Object data) {
        DS4_Doubly_Circular_LinkedList_Node<T> second = new DS4_Doubly_Circular_LinkedList_Node<>((T)data);
        if (isEmpty()){
            first  = second;
            last = second;
            second.setNext(second);
            second.setPrev(second);
        }else {
            second.setNext(first);
            second.setPrev(last);
            first.setPrev(second);
            last.setNext(second);
            first = second;
        }
        size++;
    }

    @Override
    public void addLast(java.lang.Object data) {
        DS4_Doubly_Circular_LinkedList_Node<T> grah = new DS4_Doubly_Circular_LinkedList_Node<>(null);
        grah.setData((T)data);
        if (isEmpty()) {
            first = grah;
            last = grah;
            grah.setNext(grah);
            grah.setPrev(grah);
        } else {
            grah.setPrev(last);
            grah.setNext(first);
            last.setNext(grah);
            first.setPrev(grah);
            last = grah;
        }
        size++;
    }

    @Override
    public void clear() {
        this.first = null;
        this.last = null;
        this.size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T get(int x) {
        DS4_Doubly_Circular_LinkedList_Node<T> cur = first;
        for (int y = 0; y < size; y++) {
            if (y == x) {
                return  cur.getData();
            }
            cur = cur.getNext();
        }
        return null;
    }

    @Override
    public void add(int x, java.lang.Object data) {
        if (x == 0)
            addFirst(data);
        else if (x == size)
            addLast(data);
        else {
            DS4_Doubly_Circular_LinkedList_Node<T> added = new DS4_Doubly_Circular_LinkedList_Node<>(null);
            added.setData((T)data);
            DS4_Doubly_Circular_LinkedList_Node<T> cur = first;
            for (int y = 0; y < x - 1; y++) {
                cur = cur.getNext();
            }
            added.setNext(cur.getNext());
            cur.getNext().setPrev(added);
            cur.setNext(added);
            added.setPrev(cur);
            size++;
        }
    }

    @Override
    public T remove(int x) {
        T helpME;

        if (size == 1) {
            helpME = first.getData();
            first = last = null;
        } else if (x == 0) {
            helpME = first.getData();
            first = first.getNext();
            first.setPrev(last);
            last.setNext(first);
        } else if (x == size - 1) {
            helpME = last.getData();
            last = last.getPrev();
            last.setNext(first);
            first.setPrev(last);
        } else {
            DS4_Doubly_Circular_LinkedList_Node<T> cur = first;
            for (int y = 0; y < x - 1; y++) {
                cur = cur.getNext();
            }
            DS4_Doubly_Circular_LinkedList_Node<T> grahamCrackers = cur.getNext();
            helpME = grahamCrackers.getData();
            cur.setNext(grahamCrackers.getNext());
            grahamCrackers.getNext().setPrev(cur);
        }

        size--;
        return helpME;
    }

    @Override
    public java.lang.Object set(int x, java.lang.Object data) {
        DS4_Doubly_Circular_LinkedList_Node<T> cur = first;
        for (int y = 0; y < x; y++){
            cur = cur.getNext();
        }
        java.lang.Object sure = cur.getData();
        cur.setData((T)data);
        return sure;
    }

    @Override
    public boolean isEmpty() {
        if (size == 0)
            return true;
        else
            return false;
    }
    public String toString(){
        String s = "[";
        DS4_Doubly_Circular_LinkedList_Node<T> cur = first;
        for (int x = 0; x < size; x++) {

            if (x == size - 1) {
                s += cur.getData();
            } else {
                s += cur.getData() + ", ";
            }
            cur = cur.getNext();

        }
        s += "]";
        return s;
    }
    @Override
    public String backwardsToString() {
        String s = "[";
        DS4_Doubly_Circular_LinkedList_Node<T> cur = last;
        for (int x = 0; x < size; x++) {
            if (x == size - 1) {
                s += cur.getData();
            } else {
                s += cur.getData() + ", ";
            }
            cur = cur.getPrev();
        }
        s += "]";
        return s;
    }
}

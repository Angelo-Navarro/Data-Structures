public class DS4_LinkedList<T> implements DS4_LinkedList_Interface<T>{
    private DS4_LinkedList_Node<T> first;
    private DS4_LinkedList_Node<T> last;
    private int size = 0;

    public DS4_LinkedList () {
        first = null;
        last = null;
        size = 0;
    }
    public DS4_LinkedList (Object yes){
        DS4_LinkedList_Node<T> yesyesyes = new DS4_LinkedList_Node<>();
        yesyesyes.setData((T)yes);
        first = yesyesyes;
        last = yesyesyes;
        size =1;
    }


    @Override
    public DS4_LinkedList_Node getFirstNode() {
        return first;
    }

    @Override
    public DS4_LinkedList_Node getLastNode() {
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
        Object stuff = first.getData();
        first = first.getNext();
        size--;
        if (size == 0)
            last = null;
        return (T)stuff;
    }

    @Override
    public T removeLast() {
        Object stuff = last.getData();
        if (isEmpty())
            return null;
        if (size == 1){
            stuff = first.getData();
            first = null;
            last = null;
            size--;
            return (T)stuff;
        }
        DS4_LinkedList_Node<T> cur = first;
        while (cur.getNext() != last) {
            cur = cur.getNext();
        }
        stuff = last.getData();
        cur.setNext(null);
        last = cur;
        size--;
        return (T)stuff;
    }

    @Override
    public void addFirst(Object data) {
        DS4_LinkedList_Node<T> second = new DS4_LinkedList_Node<>();
        second.setData((T)data);
        second.setNext(first);
        first = second;
        if (size == 0)
            last = second;
        size++;
    }

    @Override
    public void addLast(Object data) {
        DS4_LinkedList_Node<T> grah = new DS4_LinkedList_Node<>();
        grah.setData((T)data);
        if (!isEmpty()) {
            last.setNext(grah);
            last = grah;
        }
        else{
            first = grah;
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
        DS4_LinkedList_Node<T> cur = first;
        for (int y = 0; y < size; y++) {
            if (y == x) {
                return  cur.getData();
            }
            cur = cur.getNext();
        }
        return null;
    }

    @Override
    public void add(int x, Object data) {
        if (x == 0)
            addFirst(data);
        else if (x == size)
            addLast(data);
        else {
            DS4_LinkedList_Node<T> added = new DS4_LinkedList_Node<>();
            added.setData((T)data);
            DS4_LinkedList_Node<T> cur = first;
            for (int y = 0; y < x - 1; y++) {
                cur = cur.getNext();
            }
            added.setNext(cur.getNext());
            cur.setNext(added);
            size++;
        }
    }

    @Override
    public T remove(int x) {
        Object yes = null;
        if (x == 0){
            yes = first.getData();
            first = first.getNext();
            if (size == 1)
                last = null;
        }
        else {
            DS4_LinkedList_Node<T> cur = new DS4_LinkedList_Node<>();
            cur = first;
            for (int y = 0; y < x - 1; y++) {
                cur = cur.getNext();
            }
            yes = cur.getNext().getData();
            cur.setNext(cur.getNext().getNext());
            if (x == size-1)
                last = cur;
        }
        size--;
        return (T)yes;
    }

    @Override
    public Object set(int x, Object data) {
        DS4_LinkedList_Node<T> cur = first;
        for (int y = 0; y < x; y++){
            cur = cur.getNext();
        }
        Object sure = cur.getData();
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
        DS4_LinkedList_Node<T> cur = first;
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
}

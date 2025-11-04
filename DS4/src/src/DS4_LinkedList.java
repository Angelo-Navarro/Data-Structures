public class DS4_LinkedList<Object> implements DS4_LinkedList_Interface<Object>{
    private DS4_LinkedList_Node<Object> first;
    private DS4_LinkedList_Node<Object> last;
    private int size = 0;

    public DS4_LinkedList () {
        first = new DS4_LinkedList_Node<>();
        last = new DS4_LinkedList_Node<>();
        size = 0;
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
    public Object getFirst() {
        return first.getData();
    }

    @Override
    public Object getLast() {
        if (size == 1)
            return first.getData();
        return last.getData();
    }

    @Override
    public Object removeFirst() {
        Object stuff = first.getData();
        first.setData(null);
        return stuff;
    }

    @Override
    public Object removeLast() {
        Object stuff = last.getData();
        last.setData(null);
        return stuff;
    }

    @Override
    public void addFirst(Object data) {
        DS4_LinkedList_Node<Object> yes = new DS4_LinkedList_Node<>();
        yes.setData(data);
        if (first == null){
            first = yes;
        }else{
            DS4_LinkedList_Node<Object> second = new DS4_LinkedList_Node<>();
            second.setData(first.getData());
            first.setData(data);
            first.setNext(second);
        }
        size++;
    }

    @Override
    public void addLast(Object data) {
        DS4_LinkedList_Node<Object> grah = new DS4_LinkedList_Node<>();
        grah.setData(data);
        last.setNext(grah);
        last = grah;
        size++;
    }

    @Override
    public void clear() {
        DS4_LinkedList_Node<Object> cur = first;
        for (int x = 0; x < size; x++){
            cur.setData(null);
            cur = cur.getNext();
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Object get(int x) {
        DS4_LinkedList_Node<Object> cur = first;
        for (int y = 0; y < size; y++) {
            cur = cur.getNext();
            if (y == x) {
                return  cur.getData();
            }
        }
        return null;
    }

    @Override
    public void add(int x, Object data) {
        DS4_LinkedList_Node<Object> thing = new DS4_LinkedList_Node<>();
        thing.setData(data);
        DS4_LinkedList_Node<Object> cur = first;
        for (int y = 0; y < size; y++){
            cur = cur.getNext();
            if (y == x){
                thing.setNext(cur.getNext());
                cur.setNext (thing);
            }
        }
        size++;
    }

    @Override
    public Object remove(int x) {
        size--;
        return null;
    }

    @Override
    public Object set(int x, Object data) {
        return null;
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
        DS4_LinkedList_Node<Object> cur = first;
        for (int x = 0; x < size; x++){
            cur = first.getNext();
            if (cur.getData() == null)
                continue;
            if (x == size-1){
                s += cur.getData();
            }
            else {
                s += cur.getData() + ", ";
            }
        }
        s += "]";
        return s;
    }
}

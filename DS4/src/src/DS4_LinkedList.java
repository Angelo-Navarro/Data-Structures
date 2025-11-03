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
        return (Object) first.getData();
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
        DS4_LinkedList_Node yes = new DS4_LinkedList_Node<Object>();
        if (first == (null)){
            first.setData(data);
        }
        else {
            first.setNext(yes);
            yes.setData(first.getData());
            first.setData(data);
        }
        size();
    }

    @Override
    public void addLast(Object data) {
        DS4_LinkedList_Node grah = new DS4_LinkedList_Node<Object>();
        grah.setData(data);
        last.setNext(grah);
        last = grah;
        size();
    }

    @Override
    public void clear() {
        DS4_LinkedList_Node cur = first;
        for (int x = 0; x < size; x++){
            cur.setData(null);
            cur = cur.getNext();
        }
    }

    @Override
    public int size() {
        int diddy = 0;
        DS4_LinkedList_Node cur = first;
        while (cur.getNext() != null){
            cur = cur.getNext();
            diddy++;
        }
        this.size = diddy;
        return size;
    }

    @Override
    public Object get(int x) {
        DS4_LinkedList_Node cur = first;
        for (int y = 0; y < size; y++) {
            cur = cur.getNext();
            if (y == x) {
                return (Object) cur.getData();
            }
        }
        return null;
    }

    @Override
    public void add(int x, Object data) {
        DS4_LinkedList_Node thing = new DS4_LinkedList_Node();
        thing.setData(data);
        DS4_LinkedList_Node cur = first;
        for (int y = 0; y < size; y++){
            cur = cur.getNext();
            if (y == x){
                thing.setNext(cur.getNext());
                cur.setNext (thing);
            }
        }
        size = size();
    }

    @Override
    public Object remove(int x) {
        return null;
    }

    @Override
    public Object set(int x, Object data) {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
    public String toString(){
        String s = "[";
        DS4_LinkedList_Node<Object> cur = first;
        for (int x = 0; x < size; x++){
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

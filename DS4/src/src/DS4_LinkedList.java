public class DS4_LinkedList<T> implements DS4_LinkedList_Interface<T>{
    private DS4_LinkedList_Node<T> first;
    private DS4_LinkedList_Node<T> last;
    private int size = 0;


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
        return (T) first.getData();
    }

    @Override
    public T getLast() {
        return (T) first.getData();
    }

    @Override
    public T removeFirst() {

        return null;
    }

    @Override
    public T removeLast() {
        return null;
    }

    @Override
    public void addFirst(Object data) {
        DS4_LinkedList_Node skib = new DS4_LinkedList_Node<T>();
        skib.setData(data);
        skib.setNext(first);
        first = skib;
    }

    @Override
    public void addLast(Object data) {
        DS4_LinkedList_Node grah = new DS4_LinkedList_Node<T>();
        grah.setData(data);
        last.setNext(grah);
        last = grah;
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
        return size;
    }

    @Override
    public T get(int x) {
        return null;
    }

    @Override
    public void add(int x, Object data) {

    }

    @Override
    public T remove(int x) {
        return null;
    }

    @Override
    public T set(int x, Object data) {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}

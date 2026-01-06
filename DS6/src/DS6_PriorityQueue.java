import java.util.ArrayList;
public class DS6_PriorityQueue <E extends Comparable> implements DS6_PriorityQueueInterface<E> {
    private DS6_MinHeap queue;
    public DS6_PriorityQueue(){
        queue = new DS6_MinHeap();
    }
    @Override
    public void offer(E o) {
        queue.insert(o);
    }

    @Override
    public E poll() {
        return (E)queue.remove();
    }

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    @Override
    public void clear() {
        queue.clear();
    }

    @Override
    public E get(int x) {
        return (E)queue.dog.get(x);
    }

    @Override
    public E element() {
        if (queue.size() != 0)
            return (E)queue.dog.get(0);
        else
            return null;
    }
    public String toString(){
        return queue.toString();
    }
}

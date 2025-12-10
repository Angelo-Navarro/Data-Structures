import java.util.ArrayList;
public class DS6_MaxHeap<E extends Comparable> implements DS6_HeapInterface<E> {
    private ArrayList<E> dog = new ArrayList<E>();
    @Override
    public void insert(E item) {
        dog.add(item);
        int index = dog.size()-1;
        if (dog.size() != 1){
            if (dog.get((index*2)+1) != null){
                if (item.compareTo(dog.get((index*2)+1)) < 0){ //if the item added is greater than it's kid
                    E holder = dog.get((index*2)+1);
                    dog.set(((index*2)+1), item);
                    dog.set(index, holder);
                }
            }
            if (d )
        }
    }

    @Override
    public E remove() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return dog.isEmpty();
    }

    @Override
    public int size() {
        return dog.size();
    }

    @Override
    public void clear() {
        dog.clear();
    }
}

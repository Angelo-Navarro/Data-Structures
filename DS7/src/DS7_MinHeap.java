import java.util.ArrayList;
public class DS7_MinHeap<E extends Comparable> implements DS7_HeapInterface<E> {
    public ArrayList<E> dog = new ArrayList<E>();
    public DS7_MinHeap() {
        dog = new ArrayList<E>();
    }
    @Override
    public void insert(E item) {
        dog.add(item);
        int index = dog.size() - 1;
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (dog.get(index).compareTo(dog.get(parentIndex)) >= 0) {
                break;
            }
            E val = dog.get(parentIndex);
            dog.set(parentIndex, dog.get(index));
            dog.set(index, val);
            index = parentIndex;
        }

    }

    @Override
    public E remove() {
        if (isEmpty()) {
            return null;
        }
        E least = dog.get(0);
        E last = dog.remove(dog.size() - 1);
        if (dog.isEmpty()) {
            return least;
        }
        dog.set(0, last);
        int index = 0;
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < dog.size() &&
                    dog.get(left).compareTo(dog.get(smallest)) < 0) {
                smallest = left;
            }

            if (right < dog.size() &&
                    dog.get(right).compareTo(dog.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            E temp = dog.get(index);
            dog.set(index, dog.get(smallest));
            dog.set(smallest, temp);

            index = smallest;
        }
        return least;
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
    public E get(int index) {
        if (index >= dog.size() || index < 0)
            return null;
        else
            return dog.get(index);
    }

    @Override
    public void clear() {
        dog.clear();
    }
    public String toString(){
        String s = "[";
        for (int x = 0; x < dog.size(); x++){
            if (x == dog.size()-1){
                s += dog.get(x) + "]";
            }
            else{
                s += dog.get(x) + ", ";
            }
        }
        return s;
    }

}
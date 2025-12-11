import java.util.ArrayList;
public class DS6_MaxHeap<E extends Comparable> implements DS6_HeapInterface<E> {
    private ArrayList<E> dog = new ArrayList<E>();
    public DS6_MaxHeap() {
        dog = new ArrayList<E>();
    }
    @Override
    public void insert(E item) {
        dog.add(item);
        int index = dog.size() - 1;
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (dog.get(index).compareTo(dog.get(parentIndex)) <= 0) {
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
        E max = dog.get(0);
        E blergh = dog.remove(dog.size() - 1);
        if (dog.isEmpty()) {
            return max;
        }
        dog.set(0, blergh);
        int index = 0;
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < dog.size() &&
                    dog.get(left).compareTo(dog.get(largest)) > 0) {
                largest = left;
            }
            if (right < dog.size() &&
                    dog.get(right).compareTo(dog.get(largest)) > 0) {
                largest = right;
            }
            if (largest == index) {
                break;
            }
            E temp = dog.get(index);
            dog.set(index, dog.get(largest));
            dog.set(largest, temp);
            index = largest;
        }
        return max;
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

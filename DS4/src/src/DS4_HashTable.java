import java.util.ArrayList;
import java.util.Iterator;
public class DS4_HashTable implements Iterator, DS4_HashTable_Interface {
    ArrayList<ArrayList<DS4_Entry>> grantRupley;
    int jasonCount = 0;
    int bucketLength;
    int loadFactor;
    int bucketNumber;
    public DS4_HashTable(int bucketLength, int loadFactor, int bucketNumber){
        this.bucketLength = bucketLength;
        this.loadFactor = loadFactor;
        this.bucketNumber = bucketNumber;
    }

    @Override
    public void clear() {
        for (ArrayList<DS4_Entry> d : grantRupley){
            d.clear();
        }
    }

    @Override
    public int size() {
        return grantRupley.size();
    }

    @Override
    public int tombstones() {
        int tombstones = 0;
        for (ArrayList<DS4_Entry> x : grantRupley){
            for (DS4_Entry y : x){
                if (y == null)
                    tombstones++;
            }
        }
        return tombstones;
    }

    @Override
    public boolean contains(Object key) {
        return false;
    }

    @Override
    public Object insert(Object key, Object value) {
        return null;
    }

    @Override
    public Object remove(Object key) {
        return null;
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Object next() {
        return null;
    }
}

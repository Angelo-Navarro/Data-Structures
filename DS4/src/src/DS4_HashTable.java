import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DS4_HashTable<K, V> implements Iterator<K>, DS4_HashTable_Interface {

    private ArrayList<ArrayList<DS4_Entry>> table = new ArrayList<>();
    private int bucketLength;
    private int loadFactor;
    private int tableSize;

    public DS4_HashTable(int bucketLength, int loadFactor, int tableSize) {
        this.bucketLength = bucketLength;
        this.loadFactor = loadFactor;
        this.tableSize = tableSize;
        for (int i = 0; i < tableSize; i++) {
            table.add(new ArrayList<>());
        }
    }

    @Override
    public void clear() {
        for (ArrayList<DS4_Entry> bucket : table) {
            bucket.clear();
        }
    }

    @Override
    public int size() {
        int count = 0;
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry e : bucket) {
                if (e.value != null) count++;
            }
        }
        return count;
    }

    public int tableSize() {
        return tableSize;
    }

    @Override
    public int tombstones() {
        int tombstones = 0;
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry entry : bucket) {
                if (entry != null && entry.value == null) tombstones++;
            }
        }
        return tombstones;
    }

    @Override
    public boolean contains(Object key) {
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry entry : bucket) {
                if (entry.key.equals(key) && entry.value != null) return true;
            }
        }
        return false;
    }

    @Override
    public Object insert(Object key, Object value) {
        if (needsRebuild()) rebuild();

        DS4_Entry inserted = new DS4_Entry(key, value);
        int index = (key.hashCode() & 0x7fffffff) % tableSize;

        while (true) {
            ArrayList<DS4_Entry> bucket = table.get(index);
            for (DS4_Entry entry : bucket) {
                if (entry.key.equals(key)) {
                    Object oldValue = entry.value;
                    entry.value = value;
                    return oldValue;
                }
            }
            if (bucket.size() < bucketLength) {
                bucket.add(inserted);
                return null;
            }

            index = (index + 1) % tableSize;
        }
    }

    @Override
    public Object remove(Object key) {
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry entry : bucket) {
                if (entry.key.equals(key) && entry.value != null) {
                    Object oldValue = entry.value;
                    entry.value = null;
                    return oldValue;
                }
            }
        }
        return null;
    }

    public void rebuild() {
        ArrayList<DS4_Entry> storage = new ArrayList<>();
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry entry : bucket) {
                if (entry.value != null) storage.add(new DS4_Entry(entry.key, entry.value));
            }
        }
        tableSize *= 2;
        loadFactor *= 2;
        table = new ArrayList<>();
        for (int i = 0; i < tableSize; i++) {
            table.add(new ArrayList<>());
        }
        for (DS4_Entry entry : storage) {
            int index = (entry.key.hashCode() & 0x7fffffff) % tableSize;
            while (table.get(index).size() >= bucketLength) {
                index = (index + 1) % tableSize;
            }
            table.get(index).add(entry);
        }
    }

    private boolean needsRebuild() {
        int total = size() + 1;
        return total >= loadFactor;
    }

    public <T> Iterator<T> iterator() {
        ArrayList<T> keys = new ArrayList<>();
        for (ArrayList<DS4_Entry> bucket : table) {
            for (DS4_Entry entry : bucket) {
                if (entry.value != null) keys.add((T) entry.key);
            }
        }
        return keys.iterator();
    }
    @Override
    public boolean hasNext() {
        return false;
    }
    @Override
    public K next() {
        return null;
    }
}

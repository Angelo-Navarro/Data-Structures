import java.util.Iterator;
import java.util.ArrayList;

public class DS3_Set<M> implements SetInterface{
    private ArrayList<Object> data = new ArrayList<>();
    @Override
    public boolean add(Object o) {
        if (data.contains (o)){
            return false;
        }
        else{
            data.add(o);
            return true;
        }
    }

    @Override
    public void clear() {
        data.clear();
    }

    @Override
    public boolean contains(Object o) {
        return data.contains(o);
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public Iterator iterator() {
        /*Iterator<Object> iterator = new Iterator<Object>() {
            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public Object next() {
                return null;
            }
        };
        return iterator;
        */
         return data.iterator();
    }

    @Override
    public boolean remove(Object o) {
        return data.remove(o);
    }

    @Override
    public int size() {
        return data.size();
    }
    public Object[] toArray(){
        Object[] skib = new Object[data.size()];
        int x = 0;
        for (Object o: data){
            skib[x] = o;
            x++;
        }
        return skib;
    }
    public String toString(){
        String s = "";
        s += "[";
        for (int x = 0; x < data.size(); x++){
            if (x != data.size()-1){
                s += data.get(x) + ", ";
            }
            else{
                s += data.get(x) + "";
            }
        }
        s += "]";
        return s;
    }
}

import java.util.ArrayList;

public class MyQueue <T> implements QueueInterface<T> {
    private ArrayList<T> data = new ArrayList<>();
    @Override
    public void offer(T o) {
        data.add(o);
    }

    @Override
    public T element() {
        if (!data.isEmpty())
        {
            if (data.get(0))
            return data.get(0);
        }
        return null;
    }

    @Override
    public T poll() {
        if (!data.isEmpty())
            return data.remove(0);
        return null;
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public void clear() {
        data.clear();
    }
    public String toString (){
        String s = "[";
        for (int x = 0; x < data.size(); x++){
            if (x == data.size()-1)
                s+= data.get(x);
            else
                s+= data.get(x) + ", ";
        }
        s += "]";
        return s;
    }
}

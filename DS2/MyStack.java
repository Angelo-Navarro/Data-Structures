import java.util.ArrayList;
public class MyStack<T> implements StackInterface<T> {
    private ArrayList<T> data = new ArrayList<>();

    @Override
    public void push(T o) {
        if (data.isEmpty())
            data.add(o);
        else
            data.add (0, o);
    }

    @Override
    public T peek() {
        if (data.isEmpty())
            return null;
        else
            return data.get(0);
    }

    @Override
    public T pop() {
        if (data.isEmpty())
            return null;
        else{
            return data.remove(0);
        }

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
        String s = "[]";
        if (!data.isEmpty()) {
            s = "";
            s += "[";
            for (int x = data.size()-1; x > -1; x--) {
                if (x > 0) {
                    s += data.get(x) + ", ";
                }
                else
                    s += data.get(x) + "]";
            }
        }
        return s;
    }
}

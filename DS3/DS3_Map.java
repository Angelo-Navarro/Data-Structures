import java.util.ArrayList;

public class DS3_Map<I extends Number, S> implements MapInterface{
    private ArrayList<MapEnt> data = new ArrayList<>();
    @Override
    public void clear() {
        data.clear();
    }

    @Override
    public boolean containsKey(Object key) {
        for (int x =0; x < data.size(); x++){
            if (data.get(x).getKey().equals(key)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean containsValue(Object value) {
        for (int x =0; x < data.size(); x++){
            if (data.get(x).getValue().equals(value)){
                return true;
            }
        }
        return false;
    }

    @Override
    public DS3_Set<MapEnt> entrySet() {
        DS3_Set<MapEnt> set = new DS3_Set<>();
        for (MapEnt v: data){
            set.add (v);
        }
        return set;
    }

    @Override
    public Object get(Object o) {
        for (int x = 0; x < data.size(); x++){
            if (data.get(x).getKey().equals(o)){
                return data.get(x).getValue();
            }
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public Object put(Object key, Object value) {
        Object replacedValue = null;
       for (int x = 0; x < data.size(); x++){
           if (data.get(x).getKey().equals(key)){
               replacedValue = data.get(x).getValue();
               data.get(x).setValue(value);
               break;
           }
       }
       if (replacedValue == null) {
           data.add(new MapEnt(key, value));
       }
       return replacedValue;
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public DS3_Set keySet() {
        DS3_Set set = new DS3_Set();
        for (int x = 0; x < data.size(); x++){
            set.add(data.get(x).getKey());
        }
        return set;
    }

    @Override
    public ArrayList values() {
        ArrayList <Object> values = new ArrayList<>();
        for (int x = 0; x < data.size(); x++){
            values.add (data.get(x).getValue());
        }
        return values;
    }

    @Override
    public Object remove(Object key) {

        for (int x = 0; x < data.size(); x++){
            if (data.get(x).getKey().equals(key)){
                Object yes = data.get(x).getValue();
                data.remove (x);
                return yes;
            }
        }
        return null;
    }
}

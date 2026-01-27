import java.util.ArrayList;
import java.awt.Point;
import java.util.Collections;
public class DS8_Dijkstras {
    public static int dijkstras_Weighted (String[] edges, String vertices, char start, char end){
        ArrayList<DS8_Weighted_Node> list = new ArrayList<>();
        list.add(new DS8_Weighted_Node(start, 0));
        for (int x =0; x < vertices.length(); x++){
            list.add(new DS8_Weighted_Node(vertices.charAt(x), Integer.MAX_VALUE));
        }
        ArrayList<DS8_Weighted_Node> sorted = new ArrayList<>();
        for (DS8_Weighted_Node x : list){
            sorted.add(x);
        }
        Collections.sort(sorted);
        while (!sorted.isEmpty()){
            DS8_Weighted_Node cur = sorted.remove(0);
            if (cur.equals(end))
                return cur.getDistance();
            if (cur.equals(Integer.MAX_VALUE))
                break;
        }
        return -1;
    }
}

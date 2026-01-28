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
            if (cur.equals(end)) {
                return cur.getDistance();
            }
            if (cur.equals(Integer.MAX_VALUE)) {
                break;
            }
            for (int x =0; x < edges.length; x++){
                if (edges[x].contains(cur.getLocation() + "")){ //if it contains
                    if (edges[x].charAt(0) == cur.getLocation()){ //if it can advance
                        char iFoundYou = edges[x].charAt(1);
                        DS8_Weighted_Node yesyesyes = null;
                        for (DS8_Weighted_Node y : sorted){
                            if (y.getLocation() == iFoundYou)
                                yesyesyes = y;
                        }
                        int distance = cur.getDistance() + Integer.parseInt(edges[x].charAt(2) + "");
                        assert yesyesyes != null;
                        if (distance < yesyesyes.getDistance())
                            yesyesyes.setDistance(distance);
                    }
                }
            }
//            for (int x = 0; x < sorted.size(); x++){
//                for (String s : edges){
//                    if (s.contains(sorted.get(x).getLocation() + "")){ //if it's adjacent
//
//                        int distance = sorted.get(x).getDistance() + //edge cost?
//                        if (distance < sorted.get(x).getDistance())
//                            sorted.get(x).setDistance(distance);
//                    }
//                }
//            }
            Collections.sort(sorted);
        }
        return -1;
    }
}

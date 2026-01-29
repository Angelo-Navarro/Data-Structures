import java.util.ArrayList;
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
            DS8_Weighted_Node node = sorted.remove(0);
            if (node.getLocation() == (end)) {
                return node.getDistance();
            }
            if (node.getDistance() == (Integer.MAX_VALUE)) {
                break;
            }
            for (int x =0; x < edges.length; x++){
                if (edges[x].contains(node.getLocation() + "")){ //if it contains
                    if (edges[x].charAt(0) == node.getLocation()){ //if it can advance
                        char iFoundYou = edges[x].charAt(1);
                        ArrayList<DS8_Weighted_Node> adjacent = new ArrayList<>();
                        for (DS8_Weighted_Node y : sorted){ //finds every adjacent
                            if (y.getLocation() == iFoundYou)
                                adjacent.add(new DS8_Weighted_Node(y.getLocation(), y.getDistance()));
                        }
                        for (int i = 0; i < adjacent.size(); i++){ //for each adjacent
                            String edge = node.getLocation() + "" + adjacent.get(i).getLocation();
                            int edgeCost = 0;
                            for (String g : edges){
                                if (g.substring(0,2).equals(edge)){}
                                edgeCost = Integer.parseInt(g.substring(2));
                            }
                            int distance = adjacent.get(i).getDistance() + edgeCost;
                            if (distance < adjacent.get(i).getDistance())
                                adjacent.get(i).setDistance(distance);
                        }
                    }
                }
            }
            Collections.sort(sorted);
        }
        return -1;
    }
    public static int dijkstras_Topographical (char[][] grid, ArrayList<DS8_TerrainCost> travelCosts){
    return -1;
    }
}

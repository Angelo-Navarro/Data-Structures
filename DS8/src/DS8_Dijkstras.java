import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
public class DS8_Dijkstras {
    public static int dijkstras_Weighted (String[] edges, String vertices, char start, char end){
        ArrayList<DS8_Weighted_Node> list = new ArrayList<>();
        list.add(new DS8_Weighted_Node(start, 0));
        for (int x =0; x < vertices.length(); x++){
            if (vertices.charAt(x) != start)
                list.add(new DS8_Weighted_Node(vertices.charAt(x), Integer.MAX_VALUE));
        }
        ArrayList<DS8_Weighted_Node> sorted = new ArrayList<>();
        for (DS8_Weighted_Node x : list){
            sorted.add(x);
        }
        Collections.sort(sorted);
        while (!sorted.isEmpty()){
            DS8_Weighted_Node node = sorted.remove(0);
            if (node.getLocation() == end && node.getDistance() != Integer.MAX_VALUE) {
                return node.getDistance();
            }
            if (node.getDistance() == (Integer.MAX_VALUE)) {
                break;
            }
            for (int x =0; x < edges.length; x++){
                    if (edges[x].charAt(0) == node.getLocation()){ //if it can advance
                        char iFoundYou = edges[x].charAt(1);
                        ArrayList<DS8_Weighted_Node> adjacent = new ArrayList<>();
                        for (DS8_Weighted_Node y : sorted){ //finds every adjacent
                            if (y.getLocation() == iFoundYou)
                                adjacent.add(y);
                        }
                        for (int i = 0; i < adjacent.size(); i++){ //for each adjacent
                            String edge = node.getLocation() + "" + adjacent.get(i).getLocation();
                            int edgeCost = 0;
                            for (String g : edges){
                                if (g.substring(0,2).equals(edge)){
                                edgeCost = Integer.parseInt(g.substring(2));
                                }
                            }
                            int distance = node.getDistance() + edgeCost;
                            if (distance < adjacent.get(i).getDistance())
                                adjacent.get(i).setDistance(distance);
                        }
                    }
            }
            Collections.sort(sorted);
        }
        return -1;
    }
    public static int dijkstras_Topographical(char[][] grid, ArrayList<DS8_TerrainCost> travelCosts){
        ArrayList<DS8_Terrian_Node> list = new ArrayList<>();
        for (int x = 0; x < grid.length; x++){
            for (int y = 0; y < grid[0].length; y++){
                if (grid[x][y] == 'S'){
                    list.add(new DS8_Terrian_Node(new Point(x,y),0));
                } else {
                    list.add(new DS8_Terrian_Node(new Point(x,y), Integer.MAX_VALUE));
                }
            }
        }
        ArrayList<DS8_Terrian_Node> sorted = new ArrayList<>();
        for (DS8_Terrian_Node b : list)
            sorted.add(b);
        while (!sorted.isEmpty()){
            Collections.sort(sorted);
            DS8_Terrian_Node node = sorted.removeFirst();
            int row = (int)node.getLocation().getX();
            int col = (int)node.getLocation().getY();
            if (grid[row][col] == 'E' && node.getDistance() != Integer.MAX_VALUE) {
                return node.getDistance();
            }
            if (node.getDistance() == Integer.MAX_VALUE){
                break;
            }
            int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
            for (int[] d : dirs){
                int nr = row + d[0];
                int nc = col + d[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length){
                    char terrain = grid[nr][nc];
                    int cost = 0;
                    boolean found = false;
                    if (terrain != 'S') {
                        for (DS8_TerrainCost t : travelCosts){
                            if (t.getType() == terrain){
                                cost = t.getCost();
                                found = true;
                                break;
                            }
                        }
                        if (!found || cost == -1) continue;
                    }
                    for (DS8_Terrian_Node n : sorted){
                        if (n.getLocation().equals(new Point(nr,nc))){
                            int newDist = node.getDistance() + cost;
                            if (newDist < n.getDistance())
                                n.setDistance(newDist);
                        }
                    }
                }
            }
        }
        return -1;
    }
}

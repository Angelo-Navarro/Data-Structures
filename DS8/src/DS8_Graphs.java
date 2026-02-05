import java.util.ArrayList;
import java.awt.Point;
import java.util.Collections;
public class DS8_Graphs {
    public static ArrayList<String> bridges (String[] edges, String vertices){
        ArrayList<String> edgez = new ArrayList<>();
        ArrayList<String> bridges = new ArrayList<>();
        for (String s : edges){
            edgez.add(s);
        }
        for (int x = 0; x < edges.length; x++){
            String precedent = DS8_BFS.breadthFirstSearch_Unweighted(edges, vertices, vertices.charAt(0),vertices.charAt(vertices.length()-1));
            edgez.remove(edges[x]);
            String[] goob = new String[edgez.size()];
            int b = 0;
            for (String y : edgez){ //makes an edges thing without the edge KABOOOM
                goob[b] = y;
                b++;
            }
            String result = DS8_BFS.breadthFirstSearch_Unweighted(goob, vertices, vertices.charAt(0),vertices.charAt(vertices.length()-1));
            if (result == null || result.length() < precedent.length())
                bridges.add(edges[x]);
        }
        return bridges;
    }
}

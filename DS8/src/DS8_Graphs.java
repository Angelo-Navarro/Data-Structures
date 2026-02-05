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
            String precedent = breadthFirstSearch_Unweighted(edges, vertices, vertices.charAt(0),vertices.charAt(vertices.length()-1));
            edgez.remove(edges[x]);
            String[] goob = new String[edgez.size()];
            int b = 0;
            for (String y : edgez){ //makes an edges thing without the edge KABOOOM
                goob[b] = y;
                b++;
            }
            String result = breadthFirstSearch_Unweighted(goob, vertices, vertices.charAt(0),vertices.charAt(vertices.length()-1));
            if (result == null || result.length() < precedent.length())
                bridges.add(edges[x]);
        }
        return bridges;
    }
    
    public static String breadthFirstSearch_Unweighted(String[] edges, String vertices, char start, char end){
        DS8_Queue queue = new DS8_Queue();
        boolean[] visited = new boolean[vertices.length()];
        int[] parent = new int[vertices.length()];
        for (int i = 0; i < parent.length; i++)
            parent[i] = -1;
        int goober = vertices.indexOf(start);
        queue.offer(start + "");
        visited[goober] = true;
        while (!queue.isEmpty()){
            char boom = ((String) queue.poll()).charAt(0);
            int yes = vertices.indexOf(boom);
            if (boom == end)
                break;
            for (int i = 0; i < edges.length; i++){
                char a = edges[i].charAt(0);
                char b = edges[i].charAt(1);
                char next = 0;
                if (a == boom) next = b;
                else if (b == boom) next = a;
                else continue;
                int nextIdx = vertices.indexOf(next);
                if (!visited[nextIdx]){
                    visited[nextIdx] = true;
                    parent[nextIdx] = yes;
                    queue.offer(next + "");
                }
            }
        }
        int endIdx = vertices.indexOf(end);
        if (!visited[endIdx]) return null;
        String path = "";
        int p = endIdx;
        while (p != -1){
            path = vertices.charAt(p) + path;
            p = parent[p];
        }
        return path;
    }
}

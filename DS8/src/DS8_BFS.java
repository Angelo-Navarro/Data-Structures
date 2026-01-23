public class DS8_BFS {
    public static int breadthFirstSearch_Portals(char[][] maze){
        DS8_Queue queue = new DS8_Queue();
        int[][] distance = new int[maze.length][maze[0].length];
        for (int dude = 0; dude < maze.length; dude++){ //fills with -1
            for (int dudeMan = 0;dudeMan < maze[0].length; dudeMan++){
                distance[dude][dudeMan] = -1;
            }
        }
        int startR = -1;
        int startC = -1;
        boolean breakCheck = false;
        for (int x = 0; x < maze.length; x++){ //finds start
            for (int y = 0; y < maze[0].length; y++){
                if (maze[x][y] == 'S'){
                    startR = x;
                    startC = y;
                    breakCheck = true;
                    break;
                }
            }
            if (breakCheck)
                break;
        }
        breakCheck = false;
        queue.offer(startR + "," + startC);
        distance[startR][startC] = 0;
        while (!queue.isEmpty()){
            String coords = (String)queue.poll();
            String[] coordsParts = coords.split(",");
            int r = Integer.parseInt(coordsParts[0]);
            int c = Integer.parseInt(coordsParts[1]);
            if (maze[r][c] == 'E')
                return distance[r][c];
            if ("AaBbCcDd".contains(maze[r][c] + "")){
                String goiber = maze[r][c] + "";
                if ("ABCD".contains(maze[r][c] + "")){
                    coords = rowCol(goiber.toLowerCase(), maze);
                }else{
                    coords = rowCol(goiber.toUpperCase(), maze);
                }
                if (distance[Integer.parseInt(coords.split(",")[0])][Integer.parseInt(coords.split(",")[1])] == -1) {
                    queue.offer(coords);
                    distance[Integer.parseInt(coords.split(",")[0])][Integer.parseInt(coords.split(",")[1])] = distance[r][c] + 1;
                }
            }
            if (r-1 >= 0 && maze[r-1][c] != 'W' && distance[r-1][c] == -1){ //up
                queue.offer (r-1 + "," + c);
                distance[r-1][c] = distance[r][c] + 1;
            }
            if (c+1 < maze[0].length && maze[r][c+1] != 'W' && distance [r][c+1] == -1){ //right
                queue.offer (r + "," + (c+1));
                distance[r][c+1] = distance[r][c] + 1;
            }
            if (r+1 < maze.length && maze[r+1][c] != 'W' && distance[r+1][c] == -1){ // down
                queue.offer(r+1 + "," + c);
                distance[r+1][c] = distance[r][c] + 1;
            }
            if (c-1 >= 0 && maze[r][c-1] != 'W' && distance[r][c-1] == -1){
                queue.offer(r + "," + (c-1));
                distance[r][c-1] = distance[r][c] + 1;
            }
        }
        return -1;
    }
    public static String rowCol (String thing, char[][] maze){
        for(int x = 0; x < maze.length; x++){ //find start
            for (int y  = 0; y < maze[0].length; y++){
                String goober = maze[x][y] + "";
                if (goober.equals(thing)){
                    String dudeMan = x + "," + y;
                    return dudeMan;
                }
            }
        }
        return null;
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

import java.awt.Point;

public class DS8_DFS {
    public static boolean depthFirstSearch_Simple(char[][] maze){
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        DS8_Stack stack = new DS8_Stack();
        int startRow = 0;
        int startCol = 0;
        for(int x = 0; x < maze.length; x++){ //find start
            for (int y  = 0; y < maze[0].length; y++){
                if (maze[x][y] == 'S'){
                    startRow = x;
                    startCol = y;
                    break;
                }
            }
        }
        stack.push(startRow + "" + startCol);
        while (!stack.isEmpty()){
            String fun = (String)stack.pop();
            int r = Integer.parseInt(fun.charAt(0) + "");
            int c = Integer.parseInt(fun.charAt(1) + "");
            if (maze[r][c]=='E')
                return true;
            visited[r][c] = true;
            if (r-1 >= 0 && maze[r-1][c] != 'W' && !visited[r-1][c]){ //up
                stack.push (r-1 + "" + c);
            }
            if (c+1 < maze[0].length && maze[r][c+1] != 'W' && !visited [r][c+1]){ //right
                stack.push (r + "" + (c+1));
            }
            if (r+1 < maze.length && maze[r+1][c] != 'W' && !visited[r+1][c]){ // down
                stack.push(r+1 + "" + c);
            }
            if (c-1 >= 0 && maze[r][c-1] != 'W' && !visited[r][c-1]){
                stack.push(r + "" + (c-1));
            }
        }
        return false;
    }
    public static boolean depthFirstSearch_Portals(char[][] maze){
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        DS8_Stack stack = new DS8_Stack();
        int startRow = 0;
        int startCol = 0;
        for(int x = 0; x < maze.length; x++){ //find start
            for (int y  = 0; y < maze[0].length; y++){
                if (maze[x][y] == 'S'){
                    startRow = x;
                    startCol = y;
                    break;
                }
            }
        }
        stack.push(startRow + "" + startCol);
        while (!stack.isEmpty()){
            String fun = (String)stack.pop();
            int r = Integer.parseInt(fun.charAt(0) + "");
            int c = Integer.parseInt(fun.charAt(1) + "");
            if (maze[r][c]=='E')
                return true;
            visited[r][c] = true;
            if ("AaBb".contains(maze[r][c] + "")){

                if (maze[r][c] == 'A'){
                    String george = rowCol(r,c,'a',maze);
                    r = Integer.parseInt(george.charAt(0) + "");
                    c = Integer.parseInt(george.charAt(1) + "");
                    visited[r][c] = true;
                }
                if (maze[r][c] == 'a'){
                    String george = rowCol(r,c,'A',maze);
                    r = Integer.parseInt(george.charAt(0) + "");
                    c = Integer.parseInt(george.charAt(1) + "");
                    visited[r][c] = true;
                }
                if (maze[r][c] == 'B'){
                    String george = rowCol(r,c,'b',maze);
                    r = Integer.parseInt(george.charAt(0) + "");
                    c = Integer.parseInt(george.charAt(1) + "");
                    visited[r][c] = true;
                }
                if (maze[r][c] == 'b'){
                    String george = rowCol(r,c,'B',maze);
                    r = Integer.parseInt(george.charAt(0) + "");
                    c = Integer.parseInt(george.charAt(1) + "");
                    visited[r][c] = true;
                }
            }
            if (r-1 >= 0 && maze[r-1][c] != 'W' && !visited[r-1][c]){ //up
                stack.push (r-1 + "" + c);
            }
            if (c+1 < maze[0].length && maze[r][c+1] != 'W' && !visited [r][c+1]){ //right
                stack.push (r + "" + (c+1));
            }
            if (r+1 < maze.length && maze[r+1][c] != 'W' && !visited[r+1][c]){ // down
                stack.push(r+1 + "" + c);
            }
            if (c-1 >= 0 && maze[r][c-1] != 'W' && !visited[r][c-1]){
                stack.push(r + "" + (c-1));
            }
        }
        return false;
    }
    public static String rowCol (int r, int c, char thing, char[][] maze){
        for(int x = 0; x < maze.length; x++){ //find start
            for (int y  = 0; y < maze[0].length; y++){
                if (maze[x][y] == thing){
                    String dudeMan = r + "" + c;
                    return dudeMan;
                }
            }
        }
        return null;
    }
}

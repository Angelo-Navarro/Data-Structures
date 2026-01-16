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
            if (r-1 >= 0 && maze[r-1][c] != 'W' && visited[r-1][c] == false){ //up
                stack.push (r-1 + "" + c);
                visited[r-1][c] = true;
            }
            if (c+1 < maze[0].length && maze[r][c+1] != 'W' && visited [r][c+1] == false){ //right
                stack.push (r + "" + c+1);
            }
        }
    }
}

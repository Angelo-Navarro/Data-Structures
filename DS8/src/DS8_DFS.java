import java.awt.Point;

public class DS8_DFS {
    public static boolean depthFirstSearch_Simple(char[][] maze){
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        DS8_Stack stack = new DS8_Stack();
        int startRow = 0;
        int startCol = 0;
        boolean breakCheck = true;
        for(int x = 0; x < maze.length; x++){ //find start
            for (int y  = 0; y < maze[0].length; y++){
                if (maze[x][y] == 'S'){
                    startRow = x;
                    startCol = y;
                    breakCheck = false;
                    break;
                }
            }
            if (!breakCheck)
                break;
        }
        visited[startRow][startCol] = true;
        stack.push(startRow + "," + startCol);
        while (!stack.isEmpty()){
            String fun = (String)stack.pop();
            String[] parts = fun.split(",");
            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);
            if (maze[r][c]=='E')
                return true;
            visited[r][c] = true;
            if (r-1 >= 0 && maze[r-1][c] != 'W' && !visited[r-1][c]){ //up
                stack.push (r-1 + "," + c);
            }
            if (c+1 < maze[0].length && maze[r][c+1] != 'W' && !visited [r][c+1]){ //right
                stack.push (r + "," + (c+1));
            }
            if (r+1 < maze.length && maze[r+1][c] != 'W' && !visited[r+1][c]){ // down
                stack.push(r+1 + "," + c);
            }
            if (c-1 >= 0 && maze[r][c-1] != 'W' && !visited[r][c-1]){
                stack.push(r + "," + (c-1));
            }
        }
        return false;
    }
    public static boolean depthFirstSearch_Portals(char[][] maze) {
        int rows = maze.length;
        int cols = maze[0].length;
        boolean[][] visited = new boolean[rows][cols];
        DS8_Stack stack = new DS8_Stack();

        // Find start 'S'
        int startR = -1, startC = -1;
        outer: for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (maze[r][c] == 'S') {
                    startR = r;
                    startC = c;
                    break outer;
                }
            }
        }

        stack.push(startR + "," + startC);

        while (!stack.isEmpty()) {
            String pos = (String) stack.pop();
            String[] parts = pos.split(",");
            int r = Integer.parseInt(parts[0]);
            int c = Integer.parseInt(parts[1]);
            if (visited[r][c])
                continue;
            visited[r][c] = true;
            if (maze[r][c] == 'E')
                return true;
            char cell = maze[r][c];
            if (Character.isLetter(cell)) {
                char target = Character.isUpperCase(cell) ? Character.toLowerCase(cell) : Character.toUpperCase(cell);
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        if (maze[i][j] == target && !visited[i][j]) {
                            stack.push(i + "," + j);
                        }
                    }
                }
            }
            if (r - 1 >= 0 && maze[r - 1][c] != 'W' && !visited[r - 1][c])
                stack.push((r - 1) + "," + c);
            if (r + 1 < rows && maze[r + 1][c] != 'W' && !visited[r + 1][c])
                stack.push((r + 1) + "," + c);
            if (c - 1 >= 0 && maze[r][c - 1] != 'W' && !visited[r][c - 1])
                stack.push(r + "," + (c - 1));
            if (c + 1 < cols && maze[r][c + 1] != 'W' && !visited[r][c + 1])
                stack.push(r + "," + (c + 1));
        }

        return false;
    }

}

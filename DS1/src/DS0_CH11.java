public class DS0_CH11 {
    public static boolean isSolvable (char[][] maze, boolean[][] beenThere, int column, int row){
        if (row < 0 || row >= maze.length || column < 0 || column >= maze[0].length)
            return false;
        if (maze[row][column] == 'E')
            return true;
        else{
            if(beenThere[row][column])
                return false;
            else {
                beenThere[row][column] = true;
            }
            if (maze[row][column] == 'W')
                return false;
            else{
                return  isSolvable(maze, beenThere, column, row+1) || //Down
                        isSolvable(maze, beenThere, column, row-1) || //up
                        isSolvable(maze, beenThere, column+1, row) || //right
                        isSolvable(maze, beenThere, column-1, row); //left

            }
        }
    }
}

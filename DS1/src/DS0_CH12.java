public class DS0_CH12 {
    public void floodFill (char[][] grid, int col, int row, char toReplace, char newValue){
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length){
        }
        else{
            if (grid [row][col] == toReplace){
                grid[row][col] = newValue;
            }
            else{
                floodFill (grid, )
            }
        }
    }
}

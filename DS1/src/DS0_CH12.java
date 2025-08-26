public class DS0_CH12 {
    public static void floodFill (char[][] grid, int col, int row, char toReplace, char newValue){

            if (grid [row][col] == toReplace){
                grid[row][col] = newValue;
            }
            if (grid[row][col] == newValue){
                if (row-1 > -1 && grid [row-1][col] == toReplace)
                    floodFill (grid, col, row-1, toReplace, newValue); //up
                else if (row+1 < grid.length && grid [row+1][col] == toReplace)
                    floodFill(grid, col, row+1, toReplace, newValue);  //down
                else if (col-1 > -1 && grid [row][col-1] == toReplace)
                    floodFill(grid, col-1, row, toReplace, newValue);  //left
                else if (col+1 < grid[0].length && grid [row][col+1] == toReplace)
                    floodFill(grid, col+1, row, toReplace, newValue);  //right

        }
    }}
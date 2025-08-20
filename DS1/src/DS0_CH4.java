public class DS0_CH4 {
    public static boolean balanced (int[][] grid){
       /* for (int x = 0; x < grid.length; x++){
            grid[x][x] = 0;
        }
        */
        int side1 = 0;
        int side2 = 0;
        //side 1
        int column = 0;
        for (int r = 0; r< grid.length; r++){
            for (int c = 1; c < grid[0].length; c++) {
                if (grid[r][c] == 0) {
                    column = c;

                }
                else if (c > column){
                    side1 += grid[r][c];
                }
            }
        }
        //side2
        column = 1;
        for (int r = 1; r < grid.length; r++){
            for (int c = 0; c < grid[0].length; c++){
                if (grid[r][c] == 0){
                    column = c;
                }
                else if (c <= column){
                    side2 += grid[r][c];
                }
            }
        }
        if (side1 != side2)
            return false;
        else
            return true;
    }
}

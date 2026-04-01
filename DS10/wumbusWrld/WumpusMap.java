package wumbusWrld;

public class WumpusMap {
    public static final int NUM_ROWS = 10;
    public static final int NUM_COLUMNS = 10;
    public static final int NUM_PITS = 10;
    private WumpusSquare[][] grid = new WumpusSquare[10][10];
    private int ladderC;
    private int ladderR;
    public WumpusMap(){
        createMap();
    }
    public void createMap(){
        
    }
    public int getLadderCol(){
        return ladderC;
    }
    public int getLadderRow(){
        return ladderR;
    }
    WumpusSquare getSquare(int col, int row){
        return grid[row][col];
    }
    public String toString(){
        String s = "";
        for (int r = 0; r < grid.length; r++){
            for (int c = 0; c < grid[0].length; c++){
                s += grid[r][c].toString();
            }
            s += "\n";
        }
        return s;
    }
}

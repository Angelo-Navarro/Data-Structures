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
        grid = new WumpusSquare[][]{{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()}, };
        int pitCount = 0;
        while (pitCount != 10){
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getPit()){
                grid[row][col].setPit(true);
                pitCount++;
            }
        }
        boolean goodGold = false;
        while (!goodGold){
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getPit() && !grid[row][col].getLadder()){
                grid[row][col].setGold(true);
                goodGold = true;
            }
        }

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

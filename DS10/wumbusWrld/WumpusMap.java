package wumbusWrld;

public class WumpusMap {
    public static final int NUM_ROWS = 10;
    public static final int NUM_COLUMNS = 10;
    public static final int NUM_PITS = 10;
    private WumpusSquare[][] grid = new WumpusSquare[10][10];
    private int ladderC;
    private int ladderR;
    private int wumpusR;
    private int wumpusC;
    public WumpusMap(){
        createMap();
    }
    public void createMap(){
        grid = new WumpusSquare[][]{{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()},{new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(), new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare(),new WumpusSquare()}, };
        int pitCount = 0;
        while (pitCount != NUM_PITS){ //pits
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getPit()){
                if (grid[row][col].getBreeze()){
                    grid[row][col].setBreeze(false);
                }
                grid[row][col].setPit(true);
                //breezes
                if (row-1 > -1 && !grid[row-1][col].getPit()){ //up
                    grid[row-1][col].setBreeze(true);
                }
                if(row + 1 < grid.length && !grid[row+1][col].getPit()){ //down
                    grid[row+1][col].setBreeze(true);
                }
                if (col-1 > -1 && !grid[row][col-1].getPit()){ //left
                    grid[row][col-1].setBreeze(true);
                }
                if (col+1 < grid[0].length && !grid[row][col+1].getBreeze()){ //right
                    grid[row][col+1].setBreeze(true);
                }
                pitCount++;
            }
        }
        boolean goodGold = false;
        while (!goodGold){ //gold
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getPit() && !grid[row][col].getLadder()){
                grid[row][col].setGold(true);
                goodGold = true;
            }
        }
        boolean goodWumpus= false;
        while (!goodWumpus){ //Wumpus and stench!!!!!!!!!!!!!!!!!!!
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getPit() && !grid[row][col].getLadder()){
                grid[row][col].setWumpus(true);
                wumpusR = row;
                wumpusC = col;
                //stenches
                if (row-1 > -1 && !grid[row-1][col].getPit()){ //up
                    grid[row-1][col].setStench(true);
                }
                if(row + 1 < grid.length && !grid[row+1][col].getPit()){ //down
                    grid[row+1][col].setStench(true);
                }
                if (col-1 > -1 && !grid[row][col-1].getPit()){ //left
                    grid[row][col-1].setStench(true);
                }
                if (col+1 < grid[0].length && !grid[row][col+1].getBreeze()){ //right
                    grid[row][col+1].setStench(true);
                }
                goodWumpus = true;
            }
        }
        boolean goodLad = false;
        while (!goodLad){ //ladder
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random()*10);
            if (!grid[row][col].getGold() && !grid[row][col].getWumpus() && !grid[row][col].getPit()){
                grid[row][col].setLadder(true);
                ladderR = row;
                ladderC = col;
                goodLad = true;
            }
        }
    }
    public int getWumpusR(){return wumpusR;}
    public int getWumpusC(){return wumpusC;}
    public int getLadderCol(){
        return ladderC;
    }
    public int getLadderRow(){
        return ladderR;
    }
    public WumpusSquare[][] getGrid(){
        return grid;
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

package Puzzle;

public class PuzzleMap {
    private int moves = 676767;
    private Tile[][] layout = new Tile[4][4];
    public PuzzleMap(){
        createMap();
    }
    public void createMap(){
        layout = new Tile[][]{{new Tile(1, 0, 0), new Tile(2, 0, 1), new Tile(3, 0, 2), new Tile(4, 0, 3)}, {new Tile(5, 1, 0), new Tile(6, 1, 1), new Tile(7, 1, 2), new Tile(8, 1, 3)}, {new Tile(9, 2, 0), new Tile(10, 2, 1), new Tile(11, 2, 2), new Tile(12, 2, 3)}, {new Tile(13, 3, 0), new Tile(14, 3, 1), new Tile(15, 3, 2), new Tile(-1, 3, 2)}};
        int r = 3; // empty tile
        int c = 3;
        int holdNum = -1;
        for (int x = 0; x < moves; x++){
            if (layout[r][c].isEmpty()){
                int pos = (int) (Math.random() * 3);
                if (pos == 0){ // up
                    if (r-1 > -1){
                        holdNum = layout[r-1][c].getNum();
                        layout[r-1][c] = new Tile(-1,r-1,c); //empties
                        layout[r][c] = new Tile(holdNum,r,c); //replace
                        r-=1;
                    }
                }else if (pos == 1) { //down
                    if (r+1 < layout.length){
                        holdNum = layout[r+1][c].getNum();
                        layout[r+1][c] = new Tile(-1,r+1,c); //empties
                        layout[r][c] = new Tile(holdNum,r,c); //replace
                        r+=1;
                    }
                }else if (pos == 2){ //left
                    if (c-1 > -1){
                        holdNum = layout[r][c-1].getNum();
                        layout[r][c-1] = new Tile(-1,r,c-1); //empties
                        layout[r][c] = new Tile(holdNum,r,c); //replace
                        c-=1;
                    }
                }else if (pos == 3){ //right
                    if (c+1 < layout[0].length){
                        holdNum = layout[r][c+1].getNum();
                        layout[r][c+1] = new Tile(-1,r,c+1); //empties
                        layout[r][c] = new Tile(holdNum,r,c); //replace
                        c += 1;
                    }
                }
                }
            }
        }
        public void moveThings(int r, int c){
        int holdNum = -1;
            if (r-1 > -1 && layout[r-1][c].isEmpty()){ //up
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1,r,c);
                layout[r-1][c]= new Tile(holdNum,r-1,c);
            }
            else if (r+1 < layout.length && layout[r+1][c].isEmpty()){//down
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1,r,c);
                layout[r+1][c] = new Tile(holdNum,r+1,c);
            }else if (c-1 > -1 && layout[r][c-1].isEmpty()){ //left
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1,r,c);
                layout[r][c-1] = new Tile(holdNum,r,c-1);
            }else if (c+1 < layout[0].length && layout[r][c].isEmpty()){ //right
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1, r,c);
                layout[r][c+1] = new Tile(holdNum,r,c+1);
            } else{
                System.out.print("no moves good");
            }
        }
        public Tile[][] getLayout(){
            return layout;
        }
        public String toString(){
            String s = "";
            for (int x = 0; x < layout.length; x++){
                for (int y = 0; y < layout[0].length; y++){
                    s += layout[x][y].getNum() + " ";
                }
                s += "\n";
            }
            return s;
        }
    }

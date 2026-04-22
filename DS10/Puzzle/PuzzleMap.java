package Puzzle;

public class PuzzleMap {
    private int moves = 676767;
    private Tile[][] layout = new Tile[4][4];
    public PuzzleMap(){
        createMap();
    }
    public void createMap(){
        layout = new Tile[][]{
                {new Tile(1, 0, 0), new Tile(2, 0, 1), new Tile(3, 0, 2), new Tile(4, 0, 3)},
                {new Tile(5, 1, 0), new Tile(6, 1, 1), new Tile(7, 1, 2), new Tile(8, 1, 3)},
                {new Tile(9, 2, 0), new Tile(10, 2, 1), new Tile(11, 2, 2), new Tile(12, 2, 3)},
                {new Tile(13, 3, 0), new Tile(14, 3, 1), new Tile(15, 3, 2), new Tile(-1, 3, 3)}
        };

        int r = 3; // empty tile row
        int c = 3; // empty tile col

        for (int x = 0; x < moves; x++) {
            int dir = (int)(Math.random() * 4);
            int newR = r;
            int newC = c;
            if (dir == 0) newR--;      // up
            else if (dir == 1) newR++; // down
            else if (dir == 2) newC--; // left
            else if (dir == 3) newC++; // right
            if (newR >= 0 && newR < 4 && newC >= 0 && newC < 4) {
                Tile temp = layout[newR][newC];
                layout[newR][newC] = layout[r][c];
                layout[r][c] = temp;
                r = newR;
                c = newC;
            }
        }
        }
        public boolean moveThings(int r, int c){
            int holdNum;
            // up
            if (r > 0 && layout[r-1][c].isEmpty()) {
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1, r, c);
                layout[r-1][c] = new Tile(holdNum, r-1, c);
                return true;
            }
            // down
            else if (r < layout.length - 1 && layout[r+1][c].isEmpty()) {
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1, r, c);
                layout[r+1][c] = new Tile(holdNum, r+1, c);
                return true;
            }
            // left
            else if (c > 0 && layout[r][c-1].isEmpty()) {
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1, r, c);
                layout[r][c-1] = new Tile(holdNum, r, c-1);
                return true;
            }
            // right
            else if (c < layout[0].length - 1 && layout[r][c+1].isEmpty()) {
                holdNum = layout[r][c].getNum();
                layout[r][c] = new Tile(-1, r, c);
                layout[r][c+1] = new Tile(holdNum, r, c+1);
                return true;
            }
            else {
                System.out.print("no valid moves");
                return false;
            }
        }
        public boolean isWon(){
            int x = 1;
            for (int r = 0; r < layout.length; r++){
                for (int c = 0; c < layout[0].length; c++){
                    if (layout[r][c].getNum() != x){
                        if (layout[r][c].getNum() == -1 && (r == 3 && c == 3)){
                            return true;
                        } else{
                            return false;
                        }
                    }
                    x++;
                }
            }
            return true;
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

package Puzzle;

public class Tile {
    private int num;
    private int rowPos;
    private int colPos;
    public Tile(int num, int rowPos, int colPos){
        this.num = num;
        this.rowPos = rowPos;
        this.colPos = colPos;
    }
    public int getNum(){
        return num;
    }
    public int getRowPos(){
        return rowPos;
    }
    public int getColPos(){
        return colPos;
    }
    public void setRowPos(int rowPos){
        this.rowPos = rowPos;
    }
    public void setColPos(int colPos){
        this.colPos = colPos;
    }
    public boolean isEmpty(){
        return (num == -1 || rowPos == -1 || colPos == -1);
    }
}

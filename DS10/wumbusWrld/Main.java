package wumbusWrld;

public class Main {
    public static void main (String [] args){
        new WumpusFrame();
        WumpusMap map = new WumpusMap();
        System.out.print(map.toString());
    }
}

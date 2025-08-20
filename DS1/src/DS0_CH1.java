import java.util.ArrayList;
public class DS0_CH1 {
    public static void main (String [] args){
        int[] list = new int[2];
        list[0] = 13;
        list[1] = 7;
        /*
        list[2] = 3;
        list[3] = 4;
        list[4] = 3;
           */
        System.out.print (uniqueCount (list));
    }
    public static int uniqueCount (int[] list){
        int counter = 0;
        ArrayList <Integer> grah = new ArrayList();
        for (int x = 0; x < list.length; x++){
            if (grah.contains(list[x]) == false){
                counter++;
                grah.add (list[x]);
            }
        }
        return counter;
    }
}

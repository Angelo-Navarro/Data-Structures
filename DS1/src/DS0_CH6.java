import java.util.ArrayList;
public class DS0_CH6 {
    public static ArrayList<Integer> absoluteDifference (ArrayList<Integer> listA, ArrayList<Integer> listB){
        ArrayList<Integer> skibbydee= new ArrayList<>();
        int counter = 0;
        int small = 0;
        int biggie = 0;
        for (int x = 0; x < listA.size(); x++){
            if (listA.get(x) > listB.get(x)){
                biggie = listA.get(x);
                small = listB.get(x);
            }
            else if (listB.get(x) > listA.get(x)){
                biggie = listB.get(x);
                small = listA.get(x);
            }
            while (small != biggie){
                counter++;
                small++;
            }
            skibbydee.add(counter);
            counter = 0;
        }
        return skibbydee;
    }
}

import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.ArrayList;
public class DS3_SetJoins{
    public static void main (String [] args) throws FileNotFoundException {
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Enter the file name: ");
        String fileName = scanner.nextLine();
        File file = new File (fileName);
        Scanner fileScan = new Scanner (file);
        DS3_Set setA = new DS3_Set();
        DS3_Set setB = new DS3_Set();
        DS3_Set union = new DS3_Set();

            String line = fileScan.nextLine();
            String[] parts = line.split (" ");
            for (String s : parts){
                setA.add (Integer.parseInt(s));
                union.add (Integer.parseInt(s));
            }
            String line2 = fileScan.nextLine();
            String [] parts2 = line2.split(" ");
            for (String s : parts2){
                setB.add(Integer.parseInt(s));
                union.add (Integer.parseInt(s));
            }
            // gonna get the thingies at the saame time watch
            DS3_Set aMinusBResult = new DS3_Set();
            DS3_Set intersection = new DS3_Set();
            Iterator<Object> setAIterate = setA.iterator();
            while (setAIterate.hasNext()){
                Object next = setAIterate.next();
                if (!setB.contains(next)){
                    aMinusBResult.add (next);
                }
                else{
                    intersection.add(next);
                }
            }
            DS3_Set bMinusAResult = new DS3_Set();
            Iterator<Object> setBIterate = setB.iterator();
            while (setBIterate.hasNext()){
                Object next = setBIterate.next();
                if (!setA.contains(next)){
                    bMinusAResult.add (next);
                }
            }
            // have to fix union ughgghugh
        ArrayList <Integer> skib = new ArrayList<>();
            Iterator<Object> unionIterate = union.iterator();
            while (unionIterate.hasNext()){
                skib.add ( (Integer) unionIterate.next());
            }
            Collections.sort(skib);
            System.out.println ("\nSet A: " + setA);
            System.out.println ("Set B: " + setB);
            System.out.println ("\nUnion: " + skib);
            System.out.println ("Intersection: " + intersection);
            System.out.println ("A - B (Elements in A not in B): " + aMinusBResult);
            System.out.print ("B - A (Elements in B not in A): " + bMinusAResult);


    }
}

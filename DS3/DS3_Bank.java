import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class DS3_Bank {
    public static void main (String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner (System.in);
        System.out.print("Enter the file name: \n");
        String fileName = scanner.nextLine();
        File file = new File(fileName);
        Scanner fileScan = new Scanner (file);
        DS3_Map map = new DS3_Map();
       // DS3_Set commandSet = new DS3_Set();
        while (fileScan.hasNextLine()){
            String line = fileScan.nextLine();
            System.out.println (line);
            String [] parts = line.split (" ");
            if (parts[0].equals("OPEN")){
                if (map.containsKey(parts[1])){
                    System.out.println ("\tAccount " + parts[1] + " already exists" );
                }
                else{
                    map.put (parts[1], 0.00);
                    System.out.printf ("\tAccount " + parts[1] + " opened with balance %.1f\n", map.get(parts[1]));
                }
            }
            if (parts[0].equals("CLOSE")){
                if (!map.containsKey(parts[1])){
                    System.out.println ("\tAccount not found for closing " + parts[1]);
                }
                else {
                    map.remove(parts[1]);
                    System.out.println("\tAccount " + parts[1] + " closed");
                }
            }
            if (parts[0].equals("DEPOSIT")){
                if (!map.containsKey(parts[1])){
                    System.out.println ("\tAccount not found for deposit into " + parts[1]);
                }
                else{
                    map.put (parts[1], (double)map.get(parts[1]) + Double.parseDouble(parts[2]));
                    System.out.printf ("\tDeposited %.1f into " +parts[1]  + ", new balance %.1f\n", Double.parseDouble(parts[2]), (double) map.get(parts[1]));
                }
            }
            if (parts[0].equals("WITHDRAW")){
                if (!map.containsKey(parts[1])){
                    System.out.println ("\tAccount not found for withdrawal from " + parts[1]);
                }
                else{
                    if ((double)map.get(parts[1]) - Double.parseDouble(parts[2]) < 0){
                        System.out.println ("\tInsufficient funds for withdrawal from " + parts[1]);
                    }
                    else{
                        map.put (parts[1], (double)map.get(parts[1]) - Double.parseDouble(parts[2]));
                        System.out.printf ("\tWithdrew %.1f from " + parts[1] + ", new balance %.1f\n", Double.parseDouble(parts[2]), (double) map.get(parts[1]));
                    }
                }
            }
        }
    }
}

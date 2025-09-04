import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
public class DS1_CH3 {
    public static int[] rowSums (String fileName) throws FileNotFoundException{
        File file = new File (fileName);
        Scanner scanner = new Scanner (file);
        String buddy = scanner.nextLine();
        String[] format = buddy.split ("X");
        int rows = Integer.parseInt(format[1]);
        int col = Integer.parseInt(format[0]);
        int[][] array = new int[rows][col];
        int rowsPassed = 0;
        int colsPassed = 0;
        int total = 0;
        ArrayList<Integer> temp = new ArrayList<>();
        while(scanner.hasNextLine() && rowsPassed <= rows){
            String line = scanner.nextLine();
            String[] parts = line.trim().split(" ");
            for (int x = 0; x < col; x++){
                if (!parts[x].isEmpty()) {
                    total += Integer.parseInt(parts[x].trim());
                }
            }
            temp.add(total);
            total = 0;
            rowsPassed++;
        }
       int []george = new int[temp.size()];
        for (int y = 0; y < temp.size(); y++) {
            george[y] = temp.get(y);
        }
        return george;
    }
    public static int[] columnSums (String fileName) throws FileNotFoundException{
        File file = new File (fileName);
        Scanner scanner = new Scanner (file);
        String buddy = scanner.nextLine();
        String[] format = buddy.split ("X");
        int rows = Integer.parseInt(format[1]);
        int col = Integer.parseInt(format[0]);
        int rowsPassed= 0;
        ArrayList<Integer> temp = new ArrayList<>();
        ArrayList <String[]> collector = new ArrayList<>(); //collects rows;
        while (scanner.hasNextLine() && rowsPassed <= rows){
            String s = scanner.nextLine();
            String[] parts = s.trim().split(" ");
            collector.add(parts); //collects every row.
        }
        int columnTotal = 0;
        for (int c = 0; c < col; c++){
            for (int x = 0; x < rows; x++){
                columnTotal += Integer.parseInt(collector.get(x)[c].trim());
            }
            temp.add(columnTotal);
            columnTotal = 0;
        }
        int[] george = new int[temp.size()];
        for (int y = 0; y < temp.size(); y++) {
            george[y] = temp.get(y);
        }
        return george;

    }
}

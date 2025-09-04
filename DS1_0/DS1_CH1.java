import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;
public class DS1_CH1 {
    public static int[] sumLines (String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        if (file.exists()) {
            Scanner scanner = new Scanner(file);
            ArrayList<Integer> temp = new ArrayList<>();
            int num = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.trim().split("[,]");
                for (String s: parts){
                    if (!s.isEmpty())
                        num += Integer.parseInt(s.trim());
                }
                temp.add(num);
                num = 0;
            }
            int[] george = new int[temp.size()];
            for (int y = 0; y < temp.size(); y++) {
                george[y] = temp.get(y);
            }
            return george;
        }
        else{
            return null;
        }
    }
    }


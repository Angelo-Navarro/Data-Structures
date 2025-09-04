import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
public class DS1_CH2 {
    public static int vowelNames (String fileName) throws FileNotFoundException{
        File file = new File (fileName);
        int counter = 0;
        if (file.exists()) {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()){
                String s = scanner.nextLine();
                if ("aeiouAEIOU".contains(s.charAt(0) + "")){
                    counter++;
                }
            }
        }
        return counter;

    }
}

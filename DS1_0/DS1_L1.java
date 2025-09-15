import java.io.*;
import java.time.Instant;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;
public class DS1_L1 {
    public static void main (String[] args) throws IOException {
        File file = new File("AccessedOn.txt");
        if (!file.exists()){
            if (file.createNewFile()){
                System.out.print("file created");
            }
            else{
                System.out.print ("error");
            }
        }
        Scanner scanner = new Scanner (file);
        // googled what classes to import and what data types and methods I needed to use to access local time.
        ZonedDateTime now = ZonedDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern ("EEEE, MMMM, dd, HH:mm:ss z yyyy");
        String formattedDateTime = now.format(formatter);
        FileWriter fw = new FileWriter(file, true);
        PrintWriter pw = new PrintWriter(fw);
        pw.println (formattedDateTime);
        fw.close();
        pw.close();
    }
}

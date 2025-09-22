import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DS2_Printer_Queue {
    public static void main (String [] args) throws FileNotFoundException {
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Enter job file name: ");
        String fileName = scanner.nextLine();
        File file = new File (fileName);
        Scanner fileRead = new Scanner (file);
        MyQueue queue = new MyQueue();
        while (fileRead.hasNextLine()){ //puts each line in a queue
            String line = fileRead.nextLine();
            String[] parts = line.split (",");
            int[] parts2 = {Integer.parseInt(parts[0]), Integer.parseInt(parts[1])};
            queue.offer(parts2);
        }
        System.out.print (queue.toString());
        /*for (int x = 0; x < queue.size(); x++){
            Job currentJob = new Job (x,(int[])queue.element()[0], queue.poll());
        }
        */




    }
}

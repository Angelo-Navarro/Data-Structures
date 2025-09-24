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
            queue.offer(parts2[0]);
            queue.offer(parts2[1]);
        }
        int totalPages = 0;
        int totalJobs = queue.size()/2;
        int idleTime = 0; //make a method to calculate this later OR use an arrayList
        int waiting = 0;
        int time = 0;
        for (int x = 0; x < totalJobs; x++){
            System.out.print("\n");
            int subTime = (int) queue.poll();
            int pages = (int) queue.poll();
            totalPages += pages;
            Job currentJob = new Job (x,subTime,pages);
            if (subTime > time) {
                idleTime += subTime-time;
                time = subTime;
            }
            System.out.println ("Time " + subTime + "s: Job #" + (x+1) + " Received (" + pages + " pages)");
            System.out.println ("Time " + time + "s: Job #" + (x+1) + " Buffering Started");
            currentJob.setBufferingStart(time);
            time += 3;
            waiting += Math.abs (time-subTime);
            System.out.println ("Time " + time + "s: Job #" + (x+1) + " Finished Buffering and Started Printing");
            int printTime = pages*5;
            time += printTime;
            System.out.println ("Time " + time + "s: Job #" + (x+1) + " Finished Printing");
        }
        System.out.println("\nPrinting Simulation Complete.");
        System.out.println ("Total Print Jobs: " + totalJobs);
        System.out.println ("Total Pages: " + totalPages);
        double avgWait = (double) waiting/ (double) totalJobs;
        System.out.printf ("Average Job Wait Time: %.1fs", avgWait);
        System.out.println ("\nIdle Time: " + idleTime + "s");
    }
}

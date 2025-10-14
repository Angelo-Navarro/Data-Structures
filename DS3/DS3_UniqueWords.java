import java.io.File;
import java.util.Iterator;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.ArrayList;
public class DS3_UniqueWords {
    public static void main (String [] args) throws FileNotFoundException {
        Scanner scanner = new Scanner (System.in);
        System.out.print ("Enter the file name: ");
        String fileName = scanner.nextLine();
        File file = new File (fileName);
        Scanner fileScan = new Scanner (file);
        DS3_Set set = new DS3_Set();
        while (fileScan.hasNextLine()){
            String line = fileScan.nextLine();
            line = line.toLowerCase();
            String [] parts = line.split (" ");
            for (int x = 0; x < parts.length; x++){
                if (parts[x].toCharArray().length != 0) {
                    while (parts[x].toCharArray().length != 0 && (parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '.' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '!' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '?' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ',' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ':' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ';' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '"' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ')')) {

                            if (parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '.' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '!' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '?' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ',' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ':' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ';' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == '"' || parts[x].toCharArray()[parts[x].toCharArray().length - 1] == ')') {
                                parts[x] = parts[x].substring(0, parts[x].length() - 1);
                            }

                    }
                    if (parts[x].toCharArray().length != 0) {
                        if (parts[x].toCharArray()[0] == '(' || parts[x].toCharArray()[0] == '"') {
                            parts[x] = parts[x].substring(1, parts[x].length());
                        }
                    }
                    set.add(parts[x]);
                }
            }
        }
        System.out.print ("\n");
        Iterator<Object> setIterate = set.iterator();
        while (setIterate.hasNext()){
            Object next = setIterate.next();
            if (next.equals(" ") || ((String) next).isEmpty() || ((String) next).isBlank())
                continue;
            else if (((String) next).contains("’")){
                String s = "";
                for (int y = 0; y < ((String) next).length(); y++){
                    String part = ((String) next).charAt(y) + "";
                    if (!part.equals ("’")){
                        s += part;
                    }
                }
                System.out.println (s);
            }
            else if (!next.equals("–")) {
                System.out.println(((String) next).trim());
            }
        }
    }}
import java.io.File;
import java.util.Scanner;
public class DS1_CH4 {
    public static int largestAreaSum (String fileName){
        int max = 0;
        try{
            File file = new File (fileName);
            Scanner scanner = new Scanner (file);
            String firstRow = scanner.nextLine();
            String[] rowCol = firstRow.split("X");
            int col = Integer.parseInt(rowCol[0]);
            int row = Integer.parseInt(rowCol[1]);
            int[][] copy = new int [row][col];
            int rowsPassed = 0;
            while (scanner.hasNextLine() && rowsPassed <= row){
                String line = scanner.nextLine();
                String[] parts = line.split (" ");
                for (int x = 0; x < col; x++){
                    copy[rowsPassed][x] = Integer.parseInt(parts[x]);
                }
                rowsPassed++;
            }
            // should have a full 2d array copy
            int holder = 0;
            for (int r = 0; r < copy.length; r++){
                for (int c = 0; c < copy[0].length; c++){
                    holder += copy[r][c];
                    if (r == 0 && copy.length != 1){
                        holder += copy[r+1][c];
                    }
                    else if (copy.length != 1){
                        holder += copy[r-1][c];
                    }
                    if (c == 0 && copy[0].length != 1){
                        holder += copy[r][c+1];
                    }
                    else if (copy.length != 1){
                        holder += copy[r][c-1];
                    }
                    if (c == copy[0].length-1&& copy[0].length != 1){
                        holder += copy [r][c-1];
                    }
                    else if (copy.length != 1){
                        holder += copy[r][c+1];
                    }
                    if (r == copy.length-1 && copy.length != 1){
                        holder += copy[r-1][c];
                    }
                    else if (copy.length != 1){
                        holder += copy[r+1][c];
                    }
                    if (holder >= max || max == 0){
                        max = holder;
                    }
                }
            }

        } catch (Exception e){
            e.printStackTrace();
        }
        return max;
    }
}

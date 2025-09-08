import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileWriter;
public class DS1_L2 {
    public static void main (String[] args){
    int playerTurn = 0;
    char [][] board = checkFile();
    boolean isWon = false;
    int choice = -1;
    while ( !isWon && choice != 3) {
        if (playerTurn%2 == 0){ // P1

        }
        else{ //Computer

        }
    }
    }
    public static void drawBoard (char[][] board){
        String result = "";
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (c == 0){
                    result += " ";
                }
                result += board[r][c];
                if (c < board[0].length - 1) {
                    result += " | ";
                }
                if (c == board[0].length - 1){
                    result += " ";
                }
            }
            if (r < board.length - 1) {
                result += "\n-----------\n";
            }
        }
        System.out.print (result);
    }
    public static char[][] checkFile (){
        char[][] fileToArray = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '},
        };
        try {
            File save = new File("save.txt");
            if (save.exists()) {
                Scanner scanner = new Scanner(save);
                int rowCount = 0;
                while (scanner.hasNextLine() && rowCount < 3){
                    String line = scanner.nextLine();
                    String[] parts = line.trim().split ("[|]");
                    if (line != "\n-----------\n"){
                        for (int c = 0; c < parts.length; c++){
                            fileToArray[rowCount][c] = parts[c].toCharArray()[0];
                        }
                        rowCount++;
                    }
                    else{
                        rowCount++;
                    }
                }
            } else {
                try {
                    if (save.createNewFile()) {
                        return fileToArray;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return fileToArray;
        }
    }
}

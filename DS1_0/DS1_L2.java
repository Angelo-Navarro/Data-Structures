import java.io.*;
import java.util.Scanner;

public class DS1_L2 {
    public static void main (String[] args) throws IOException {
        char[][] board = {
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
        };

            File save = new File("save.txt");
            if (save.exists()) {
                Scanner scanner = new Scanner(save);
                int rowCount = 0;
                while (scanner.hasNextLine() && rowCount < 3){
                    String line = scanner.nextLine();
                    String[] parts = line.trim().split (" ");
                    for (int c = 0; c < parts.length; c++){
                        board[rowCount][c] = parts[c].toCharArray()[0];
                    }
                    rowCount++;
                }
            }
            else {
                if (save.createNewFile()) {
                    System.out.print ("file created");
                }
                else{
                    System.out.print ("error making file");
                }
            }

    int playerTurn = 0;
    boolean isWon = false;
    int row = -1;
    int col = -1;
    boolean check = true;
    Scanner scanner = new Scanner (System.in);
    while ( !isWon && row != 3 && col != 3) {
        drawBoard(board);
        if (playerTurn%2 == 0){// P1 X
            do {
                System.out.print("\nEnter a column from 0 - 2:");
                col = scanner.nextInt();
                if (col == 3)
                    break;
                System.out.print("\nEnter a row from 0 - 2:");
                row = scanner.nextInt();
                if (row == 3)
                    break;
                if (board[row][col] == 'N'){
                    check = false;
                }
            } while (check);
            if (row != 3 && col != 3) {
                board[row][col] = 'X';
            }

            playerTurn++;
        }
        else{
            playerTurn++;//Computer 0

        }
    }
    //saveFile(board, save);
        FileWriter fw = new FileWriter(save, false);
        PrintWriter pw = new PrintWriter(fw);
        for (int r = 0; r < board.length; r++){
            for (int c = 0; c < board[0].length; c++){
                pw.print (board[r][c] + " ");
            }
            pw.print ("\n");
        }
    }
    public static void drawBoard (char[][] board){
        String result = "";
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (c == 0){
                    result += " ";
                }
                if (board[r][c] != 'N') {
                    result += board[r][c];
                }else{
                    result += ' ';
                }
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
        System.out.print (result + "\nEntering a 3 for the column or row will save the game.\n");
    }
    public static char[][] checkFile (){// checks if it exists and makes it if it doesn't
        char[][] fileToArray = {
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
        };
        try {
            File save = new File("save.txt");
            if (save.exists()) {
                Scanner scanner = new Scanner(save);
                int rowCount = 0;
                while (scanner.hasNextLine() && rowCount < 3){
                    String line = scanner.nextLine();
                    String[] parts = line.trim().split (" ");
                        for (int c = 0; c < parts.length; c++){
                            fileToArray[rowCount][c] = parts[c].toCharArray()[0];
                        }
                        rowCount++;
                    }
                }
            else {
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
        /*public static void saveFile (char[][] board, File file){ //saves file

                FileWriter fw = new FileWriter(file, false);
                PrintWriter pw = new PrintWriter(fw);
                for (int r = 0; r < board.length; r++){
                    for (int c = 0; c < board[0].length; c++){
                        pw.print (board[r][c] + " ");
                    }
                    pw.print ("\n");
                }

        }*/
    }


import java.io.*;
import java.util.Scanner;

public class DS1_L2 {
    public static void main (String[] args) throws IOException {
        char[][] board = {
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
                {'N', 'N', 'N'},
        };
        int checker = -1;
            File save = new File("save.txt");
            if (save.exists()) {
                Scanner scanner = new Scanner(save);
                int rowCount = 0;
                while (rowCount < 3){
                    String line = scanner.nextLine();
                    String[] parts = line.split (" ");
                    for (int c = 0; c < parts.length; c++){
                        board[rowCount][c] = parts[c].charAt(0);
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
    while ( !isWon && row != 3 && col != 3 && !isCat(board)) {
        drawBoard(board);
        if (playerTurn%2 == 0){// P1 X
            check = true;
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
            isWon = isWinner(board, 'X');
            playerTurn++;
        }
        else{ //Computer 0
            int compRow = -1;
            int compCol = -3;
            check = true;
            do {
                compRow = (int) (Math.random() * 3);
                compCol = (int) (Math.random() * 3);
                if (board[compRow][compCol] =='N'){
                    System.out.print ("im being run");
                    check = false;
                }
            } while (check);
            if (compRow != 3 && compCol != 3){
                board[compRow][compCol] = 'O';
                System.out.print ("Computer placed at [" + compRow + "," + compCol + "]\n");
            }
            isWon = isWinner(board, 'O');
            playerTurn++;
        }
    }
        FileWriter fw = new FileWriter(save, false);
        PrintWriter pw = new PrintWriter(fw);
    if (row == 3 || col == 3) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                pw.print(board[r][c] + " ");
            }
            if (row != board.length - 1) {
                pw.print("\n");
            }
        }
        checker = 0;
    }
    else if (isWon){
        char winner = ' ';
        if (playerTurn%2 != 0){
            winner = 'X';
        }
        else{
            winner = '0';
        }
        drawBoard(board);
        System.out.print ("The winner is " + winner + "!!!");
        save.delete();
        pw.print ("N N N \nN N N \nN N N ");
        checker = 0;
    }
    else if (isCat(board)){
        drawBoard(board);
        System.out.println ("Cat game :-(");
        save.delete();
        pw.print ("N N N \nN N N \nN N N ");
    }
    pw.close();
    fw.close();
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
        public static boolean isWinner (char [][] board, char player){
            boolean hm = false;
            if (player == 'O'){
                // for O's going vertical on the left column
                if (board [0][0] == 'O' && board [1][0] == 'O' && board [2][0] == 'O'){
                    hm = true;
                }
                // for O's going vertical in the middle column
                else if (board [0][1] == 'O' && board [1][1] == 'O' && board [2][1] == 'O'){
                    hm = true;
                }
                // for O's going vertical on the right column
                else if (board [0][2] == 'O' && board [1][2] == 'O' && board [2][2] == 'O'){
                    hm = true;
                }
                // for O's going horizontal on the 1st row
                else if (board [0][0] == 'O' && board [0][1] == 'O' && board [0][2] == 'O'){
                    hm = true;
                }
                // for O's going horizontal on the 2nd row
                else if (board [1][0] == 'O' && board [1][1] == 'O' && board [1][2] == 'O'){
                    hm = true;
                }
                // for O's going horizontal on the 3rd row
                else if (board [2][0] == 'O' && board [2][1] == 'O' && board [2][2] == 'O'){
                    hm = true;
                }
                //for O's crossing left to right down
                else if (board [0][0] == 'O' && board [1][1] == 'O' && board [2][2] == 'O'){
                    hm = true;
                }
                //for O's crossing left to write up
                else if (board [2][0] == 'O' && board [1][1] == 'O' && board [0][2] == 'O'){
                    hm = true;
                }
            }
            else if (player == 'X'){
                // for X's going vertical on the left column
                if (board [0][0] == 'X' && board [1][0] == 'X' && board [2][0] == 'X'){
                    hm = true;
                }
                // for X's going vertical in the middle column
                else if (board [0][1] == 'X' && board [1][1] == 'X' && board [2][1] == 'X'){
                    hm = true;
                }
                // for X's going vertical on the right column
                else if (board [0][2] == 'X' && board [1][2] == 'X' && board [2][2] == 'X'){
                    hm = true;
                }
                // for X's going horizontal on the 1st row
                else if (board [0][0] == 'X' && board [0][1] == 'X' && board [0][2] == 'X'){
                    hm = true;
                }
                // for X's going horizontal on the 2nd row
                else if (board [1][0] == 'X' && board [1][1] == 'X' && board [1][2] == 'X'){
                    hm = true;
                }
                // for X's going horizontal on the 3rd row
                else if (board [2][0] == 'X' && board [2][1] == 'X' && board [2][2] == 'X'){
                    hm = true;
                }
                //for X's crossing left to right down
                else if (board [0][0] == 'X' && board [1][1] == 'X' && board [2][2] == 'X'){
                    hm = true;
                }
                //for X's crossing left to write up
                else if (board [2][0] == 'X' && board [1][1] == 'X' && board [0][2] == 'X'){
                    hm = true;
                }
            }
            return hm;
        }
        public static boolean isCat (char[][] board){
            int total = 0;
            for (int r = 0; r < board.length; r++){
                for (int c = 0; c < board[0].length; c++){
                    if (board[r][c] != 'N')
                        total++;
                }
            }
            if (total == 9  && (isWinner(board, 'O') || isWinner(board, 'X')) != true )
                return true;
            else
                return false;
        }
    }


import java.util.Scanner;
public class DS2_Infix_Postfix_Calculator {
   public static void main (String [] args){
       MyStack stack = new MyStack();
       Scanner scanner = new Scanner(System.in);
       System.out.print ("Enter your function twin: ");
       scanner.nextLine();
       String function = scanner.nextLine();
       System.out.print (infixToPostfix(function));
   }
    public static String infixToPostfix(String infix) {
        MyStack operators = new MyStack();
        String[] parts = infix.split(" ");
        String s = "";

        for (int x = 0; x < parts.length; x++) {
            if ("+*/()-".contains(parts[x])) {
                if (operators.isEmpty()) {
                    operators.push(parts[x]);
                } else if (parts[x].equals("+")) {
                    if (operators.peek().equals("-")) {
                        s += operators.pop() + " ";
                        operators.push(parts[x]);
                    } else
                        operators.push(parts[x]);
                } else if (parts[x].equals("-")) {
                    if (operators.peek().equals("+")) {
                        s += operators.pop() + " ";
                        operators.push(parts[x]);
                    } else
                        operators.push(parts[x]);
                } else if (parts[x].equals("/")) {
                    if (operators.peek().equals("*")) {
                        s += operators.pop() + " ";
                        operators.push(parts[x]);
                    } else
                        operators.push(parts[x]);
                } else if (parts[x].equals("*")) {
                    if (operators.peek().equals("/")) {
                        s += operators.pop() + " ";
                        operators.push(parts[x]);
                    } else
                        operators.push(parts[x]);
                } else if (parts[x].equals("(")) {
                    operators.push(parts[x]);
                } else if (parts[x].equals(")")) {
                    while (!operators.isEmpty() && !operators.peek().equals("(")) {
                        s += operators.pop() + " ";
                    }
                    if (!operators.isEmpty()) {
                        operators.pop();
                    }
                }
            } else {
                s += parts[x] + " ";
            }
        }

        while (!operators.isEmpty()) {
            s += operators.pop() + " ";
        }

        return s.trim();
    }
    public static 

}

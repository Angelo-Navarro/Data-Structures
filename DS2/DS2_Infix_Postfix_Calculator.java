import java.util.Scanner;
public class DS2_Infix_Postfix_Calculator {
   public static void main (String [] args){
       MyStack stack = new MyStack();
       Scanner scanner = new Scanner(System.in);
       System.out.print ("Enter an equation in infix form (separating values and operators with spaces): ");
       String function = scanner.nextLine();
       System.out.println ("\nPostfix Form: " + infixToPostfix(function));
       double solution = solvePostfix(infixToPostfix(function));
       System.out.printf ("Result: %.2f", solution);
   }
    public static String infixToPostfix(String infix) {
        MyStack operators = new MyStack();
        String[] parts = infix.split(" ");
        String s = "";

        for (int x = 0; x < parts.length; x++) {
            if ("+*/()-^".contains(parts[x])) {
                if (operators.isEmpty()) {
                    operators.push(parts[x]);
                } else if (parts[x].equals("+")) {
                    while (!operators.isEmpty() && ("+-*/^".contains(operators.peek() + "")) &&
                            !operators.peek().equals("(")) {
                        s += operators.pop() + " ";
                    }
                    operators.push(parts[x]);
                } else if (parts[x].equals("-")) {
                    while (!operators.isEmpty() && ("+-*/^".contains(operators.peek() + "")) &&
                            !operators.peek().equals("(")) {
                        s += operators.pop() + " ";
                    }
                    operators.push(parts[x]);
                } else if (parts[x].equals("*")) {
                    while (!operators.isEmpty() && ("*/^".contains(operators.peek() + "")) &&
                            !operators.peek().equals("(") && !operators.peek().equals("+") &&
                            !operators.peek().equals("-")) {
                        s += operators.pop() + " ";
                    }
                    operators.push(parts[x]);
                } else if (parts[x].equals("/")) {
                    while (!operators.isEmpty() && ("*/^".contains(operators.peek() + "")) &&
                            !operators.peek().equals("(") && !operators.peek().equals("+") &&
                            !operators.peek().equals("-")) {
                        s += operators.pop() + " ";
                    }
                    operators.push(parts[x]);
                } else if (parts[x].equals("^")) {
                    while (!operators.isEmpty() && operators.peek().equals("^")) {
                        s += operators.pop() + " ";
                    }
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
    public static double solvePostfix (String postFix){
        MyStack operands = new MyStack();
        String [] parts = postFix.split (" ");
        double solution = 0;
        for (int x = 0; x < parts.length; x++){
            if (!"+-*/^".contains(parts[x])) {
                operands.push(parts[x]);
            }
            if ("+-*/^".contains (parts[x])){
                double b = Double.parseDouble((String)operands.pop());
                double a = Double.parseDouble((String)operands.pop());
                if (parts[x].equals("+")){
                    operands.push(String.valueOf(a+b));
                }
                if (parts[x].equals ("-")){
                    operands.push (String.valueOf(a-b));
                }
                if (parts[x].equals ("*")){
                    operands.push (String.valueOf(a*b));
                }
                if (parts[x].equals ("/")){
                    operands.push (String.valueOf(a/b));
                }
                if (parts[x].equals ("^")){
                    operands.push (String.valueOf(Math.pow(a,b)));
                }
            }
        }
        solution = Double.parseDouble((String)operands.pop());
        return solution;
    }


}

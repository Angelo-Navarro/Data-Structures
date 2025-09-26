import java.util.Scanner;
public class DS2_Infix_Postfix_Calculator {
   public static void main (String [] args){
       MyStack stack = new MyStack();
       Scanner scanner = new Scanner(System.in);
       System.out.print (infixToPostfix("3 + 4 * 2 / ( 1 - 5 )"));
   }
   public static String infixToPostfix (String infix){
       MyStack operators = new MyStack();
       String [] parts = infix.split (" ");
       String s  = "";
       for (int x = 0; x < parts.length; x++){
           if ("+*/()-".contains (parts[x])){
               if (operators.isEmpty()){
                   operators.push (parts[x]);
               }
               if (parts[x] == "+"){
                   if (operators.peek() == "-"){
                       s += operators.pop() + " ";
                       operators.push (parts[x]);
                   }
                   else
                       operators.push(parts[x]);
               }
               if (parts[x] == "-"){
                   if (operators.peek() == "+"){
                       s += operators.pop() + " ";
                       operators.push (parts[x]);
                   }
                   else
                       operators.push (parts[x]);
               }
               if (parts[x] == "/"){
                   if (operators.peek() == "*"){
                       s += operators.pop() + " ";
                       operators.push (parts[x]);
                   }
                   else
                       operators.push(parts[x]);
               }
               if (parts[x] == "*"){
                   if (operators.peek() == "/"){
                       s+= operators.pop() + " ";
                       operators.push (parts[x]);
                   }
                   else
                       operators.push (parts [x]);
               }
               if (parts[x] == "("){
                   operators.push (parts[x]);
               }
               if (parts[x] == ")"){
                   while (operators.peek() != "("){
                       s += operators.pop() + " ";
                   }
                   operators.pop();
               }
           }
           else{
               s += parts[x] + " ";
           }
       }
       if (!operators.isEmpty()){
           for (int x = operators.size(); x > -1; x--){
               s += operators.pop() + " ";
           }
       }
       return s;
   }

}

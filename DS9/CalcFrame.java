import javax.swing.*;

public class CalcFrame extends JFrame{
    private JTextField txtOperand1 = new JTextField();
    private JLabel txtOperation = new JLabel();
    private JLabel txtOperand2 = new JLabel();
    //buttons
    private JButton one = new JButton("1");
    private JButton two = new JButton("2");
    private JButton three = new JButton("3");
    private JButton four = new JButton("4");
    private JButton five = new JButton("5");
    private JButton six = new JButton("6");
    private JButton seven = new JButton("7");
    private JButton eight = new JButton("8");
    private JButton nine = new JButton("9");
    private JButton zero = new JButton("0");
    private JButton add = new JButton("+");
    private JButton subtract = new JButton("-");
    private JButton multiply = new JButton("*");
    private JButton divide = new JButton("/");
    private JButton clear = new JButton("C");
    private JButton decimal = new JButton(".");
    private JButton plusMinus = new JButton("-/+");
    private JButton equal = new JButton("=");
    
    public CalcFrame(){
        super("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(400,400);

        txtOperand1.setBounds(35,40,300,40);
        txtOperand1.setEditable(false);
        txtOperand1.setHorizontalAlignment(SwingConstants.RIGHT);
        add(txtOperand1);
        txtOperand2.setBounds(0,0,335,20);
        txtOperand2.setHorizontalAlignment(4);
        txtOperand2.setVisible(true);
        add(txtOperand2);
        txtOperation.setBounds(20,20,315,20);
        txtOperation.setHorizontalAlignment(4);
        txtOperation.setVisible(true);
        add(txtOperation);

        one.setBounds(35,140,50,50);
        add(one);
        one.addActionListener(e -> clicked(one.getText()));

        two.setBounds(90,140,50,50);
        add(two);
        two.addActionListener(e -> clicked(two.getText()));

        three.setBounds(145,140,50,50);
        add(three);
        three.addActionListener(e -> clicked(three.getText()));

        four.setBounds(35,195,50,50);
        add(four);
        four.addActionListener(e -> clicked(four.getText()));

        five.setBounds(90,195,50,50);
        add(five);
        five.addActionListener(e -> clicked(five.getText()));

        six.setBounds(145,195,50,50);
        add(six);
        six.addActionListener(e -> clicked(six.getText()));

        seven.setBounds(35,250,50,50);
        add(seven);
        seven.addActionListener(e -> clicked(seven.getText()));

        eight.setBounds(90,250,50,50);
        add(eight);
        eight.addActionListener(e -> clicked(eight.getText()));

        nine.setBounds(145,250,50,50);
        add(nine);
        nine.addActionListener(e -> clicked(nine.getText()));

        zero.setBounds(200,140,50,160);
        add(zero);
        zero.addActionListener(e -> clicked(zero.getText()));

        // action buttons
        equal.setBounds(35,305,300,50);
        add(equal);
        equal.addActionListener(e -> clicked(equal.getText()));

        divide.setBounds(255,250,50,50);
        add (divide);
        divide.addActionListener(e -> clicked(divide.getText()));

        multiply.setBounds(255,195,50,50);
        add(multiply);
        multiply.addActionListener(e -> clicked(multiply.getText()));

        subtract.setBounds(255,140, 50,50);
        add(subtract);
        subtract.addActionListener(e -> clicked(subtract.getText()));

        add.setBounds(255,85,50,50);
        add(add);
        add.addActionListener(e -> clicked(add.getText()));

        clear.setBounds(200,85,50,50);
        add(clear);
        clear.addActionListener(e -> clicked(clear.getText()));

        plusMinus.setBounds(145,85,50,50);
        add(plusMinus);
        plusMinus.addActionListener(e -> clicked(plusMinus.getText()));

        decimal.setBounds(90,85,50,50);
        add(decimal);
        decimal.addActionListener(e -> clicked(decimal.getText()));
        setVisible(true);
    }
    public void clicked (String s){
        if (s.equals("-/+") && !txtOperand1.getText().contains("-/+") && !txtOperand1.getText().equals(".") && !txtOperand1.getText().isEmpty()){
            if(txtOperand1.getText().charAt(0) == '-'){
                txtOperand1.setText(txtOperand1.getText().substring(1));
            }
            else {
                txtOperand1.setText("-" + txtOperand1.getText());
            }
        }
        if("+-/*C=".contains(s)){
            if (txtOperand1.getText().equals(".")){
                txtOperand1.setText("0");
            }
            if (s.equals("C")) {
                txtOperand1.setText("");
                txtOperand2.setText("");
                txtOperation.setText("");
            }
            if (s.equals("=") && !txtOperand1.getText().isEmpty() && !txtOperand2.getText().isEmpty() && !txtOperation.getText().isEmpty()){
                txtOperand1.setText(maths(txtOperand1.getText(),txtOperand2.getText(),txtOperation.getText()));
                txtOperand2.setText("");
                txtOperation.setText("");
            }
            if ("+-/*".contains(s)){
                String pastOperator = txtOperation.getText();
                txtOperation.setText(s);
                if (!txtOperand1.getText().isEmpty() && !txtOperand2.getText().isEmpty()){
                    String placeHold = txtOperand1.getText();
                    txtOperand1.setText(maths(txtOperand1.getText(),txtOperand2.getText(),pastOperator));
                    txtOperand2.setText(placeHold);
                }
                if (!txtOperand1.getText().isEmpty() && !txtOperand1.getText().equals(".")){
                    txtOperand2.setText(txtOperand1.getText());
                    txtOperand1.setText("");
                }
            }
        }
        else if (!s.equals("-/+")){
            if (s.equals(".")) {
                if (!txtOperand1.getText().contains("."))
                    txtOperand1.setText(txtOperand1.getText() + ".");
            }
            else {
                txtOperand1.setText(txtOperand1.getText() + s);
            }
        }
    }
    public String maths (String operand1, String operand2, String operator){
        double operandOne = Double.parseDouble(operand1);
        double operandTwo = Double.parseDouble(operand2);
        if (operandOne == 0){
            return "Cannot divide by zero, please clear";
        }
        String product = "";
        if (operator.equals("+")){
            product = operandTwo + operandOne + "";
        }
        if (operator.equals("-")){
            product = operandTwo - operandOne + "";
        }
        if (operator.equals("/")){
            product = operandTwo/operandOne + "";
        }
        if (operator.equals("*")){
            product = operandTwo*operandOne + "";
        }
        return product;
    }
}

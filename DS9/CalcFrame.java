import javax.swing.*;

public class CalcFrame extends JFrame{
    private JTextField txtOperand1 = new JTextField();
    private JLabel txtOperation = new JLabel();
    private JLabel txtOperand2 = new JLabel();
    //buttons
    private JButton one = new JButton();
    private JButton two = new JButton();
    private JButton three = new JButton();
    private JButton four = new JButton();
    private JButton five = new JButton();
    private JButton six = new JButton();
    private JButton seven = new JButton();
    private JButton eight = new JButton();
    private JButton nine = new JButton();
    private JButton zero = new JButton();
    private JButton add = new JButton();
    private JButton subtract = new JButton();
    private JButton multiply = new JButton();
    private JButton divide = new JButton();
    private JButton clear = new JButton();
    private JButton decimal = new JButton();
    private JButton plusMinus = new JButton();
    private JButton equal = new JButton();
    
    public CalcFrame(){
        super("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
        setLayout(null);
    }
}

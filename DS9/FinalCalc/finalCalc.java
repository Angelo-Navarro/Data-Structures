package FinalCalc;
import javax.swing.*;
import java.text.NumberFormat;
import java.util.ArrayList;
public class finalCalc extends JFrame { //fix yo letter numbers without using AI like jason zhao because he used AI really bad its not ok man!
    private JLabel lbl_TotalWeight = new JLabel("Total Term Weight:");
    private JFormattedTextField txt_TotalWeight = new JFormattedTextField(java.text.NumberFormat.getIntegerInstance());
    private JLabel lbl_FinalWeight = new JLabel("Final Weight:");
    private JFormattedTextField txt_FinalWeight = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_numTerms = new JLabel("# of Terms:");
    private JComboBox<Integer> cmb_numTerms;
    private JLabel lbl_DesiredGrade = new JLabel("Grade Wanted:");
    private JFormattedTextField txt_DesiredGrade = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_term1 = new JLabel("Term 1 Grade:");
    private JFormattedTextField txt_term1 = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_term2 = new JLabel("Term 2 Grade:");
    private JFormattedTextField txt_term2 = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_term3 = new JLabel("Term 3 Grade:");
    private JFormattedTextField txt_term3 = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_term4 = new JLabel("Term 4 Grade:");
    private JFormattedTextField txt_term4 = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JLabel lbl_term5 = new JLabel("Term 5 Grade:");
    private JFormattedTextField txt_term5 = new JFormattedTextField(NumberFormat.getIntegerInstance());
    private JButton calculate = new JButton("Calculate");
    private JButton clear = new JButton("Clear");
    private ArrayList<JFormattedTextField> terms = new ArrayList<>();
    private ArrayList<JFormattedTextField> allTextFields = new ArrayList<>();
    private JLabel talkie = new JLabel("Calculate grade required on final");
    private JLabel answer = new JLabel("");
    public finalCalc(){
        super("Final Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(350,650);
        lbl_TotalWeight.setBounds(20,30,200,30);
        add(lbl_TotalWeight);
        lbl_FinalWeight.setBounds(20,70,200,30);
        add(lbl_FinalWeight);
        lbl_DesiredGrade.setBounds(20,150,200,30);
        add(lbl_DesiredGrade);
        lbl_numTerms.setBounds(20,110,200,30);
        add(lbl_numTerms);
        Integer[] numbers = {1,2,3,4,5};
        cmb_numTerms = new JComboBox<>(numbers);
        comboComboIWantCanes();
        cmb_numTerms.setBounds(175,110,150,30);
        add(cmb_numTerms);
        cmb_numTerms.addActionListener(e -> comboComboIWantCanes());
        txt_TotalWeight.setBounds(175,30,150,30);
        add(txt_TotalWeight);
        txt_FinalWeight.setBounds(175,70,150,30);
        add(txt_FinalWeight);
        txt_DesiredGrade.setBounds(175,150,150,30);
        add(txt_DesiredGrade);
        lbl_term1.setBounds(20,250,200,30);
        add(lbl_term1);
        txt_term1.setBounds(175,250,150,30);
        add(txt_term1);
        lbl_term2.setBounds(20,290,200,30);
        add(lbl_term2);
        txt_term2.setBounds(175,290,150,30);
        add(txt_term2);
        lbl_term3.setBounds(20,330,200,30);
        add(lbl_term3);
        txt_term3.setBounds(175,330,150,30);
        add(txt_term3);
        lbl_term4.setBounds(20,370,200,30);
        add(lbl_term4);
        txt_term4.setBounds(175,370,150,30);
        add(txt_term4);
        lbl_term5.setBounds(20,410,200,30);
        add(lbl_term5);
        txt_term5.setBounds(175,410,150,30);
        add(txt_term5);
        terms.add(txt_term1);
        terms.add(txt_term2);
        terms.add(txt_term3);
        terms.add(txt_term4);
        terms.add(txt_term5);
        allTextFields.add(txt_term1);
        allTextFields.add(txt_term2);
        allTextFields.add(txt_term3);
        allTextFields.add(txt_term4);
        allTextFields.add(txt_term5);
        allTextFields.add(txt_DesiredGrade);
        allTextFields.add(txt_FinalWeight);
        allTextFields.add(txt_TotalWeight);
        talkie.setBounds(0,530,350,30);
        talkie.setHorizontalAlignment(SwingConstants.CENTER);
        add(talkie);
        clear.setBounds(20,490,305,30);
        add(clear);
        clear.addActionListener(e -> clicked(1));
        calculate.setBounds(20,450,305,30);
        add(calculate);
        calculate.addActionListener(e -> clicked(2));
        answer.setBounds(0,560,350,30);
        answer.setHorizontalAlignment(0);
        add(answer);
        txt_TotalWeight.setText("85");
        txt_FinalWeight.setText("15");
        txt_DesiredGrade.setText("90");

        setVisible(true);
    }
    public void clicked(int codeNum){
        boolean safe  = true;
        if (codeNum == 1){ //clear
            for (JFormattedTextField j : terms){
                j.setValue(null);
            }
            answer.setText("");
        }else if (codeNum == 2){ //calculate
            for (JFormattedTextField j : allTextFields){
                if (!j.isEnabled())
                    continue;
                if (j.getText().isEmpty()){ //is empty
                    j.setValue(null);
                    JFrame error3 = new JFrame("error 3");
                    error3.setSize(200,200);
                    JLabel error3Msg = new JLabel("Fill in all required fields");
                    error3Msg.setHorizontalAlignment(0);
                    error3Msg.setBounds(0,50,200,100);
                    error3.add(error3Msg);
                    error3.setVisible(true);
                    safe = false;
                    break;
                }
                if (!j.getText().contains(",") && !j.getText().matches("\\d+")){ //if letter
                    JFrame error = new JFrame();
                    error.setName("error!");
                    error.setSize(200,200);
                    JLabel errorMsg = new JLabel("You can ONLY use numbers.");
                    errorMsg.setBounds(0,50,200,100);
                    errorMsg.setHorizontalAlignment(0);
                    error.add(errorMsg);
                    error.setVisible(true);
                    safe = false;
                    break;
                }
                if (j.getText().contains(",") || Integer.parseInt(j.getText()) > 100){ //if >100
                    JFrame error2 = new JFrame("error!");
                    error2.setSize(200,200);
                    JLabel errorMsg2 = new JLabel("#'s MUST BE <= 100");
                    errorMsg2.setBounds(0,50,200,100);
                    errorMsg2.setHorizontalAlignment(0);
                    error2.add(errorMsg2);
                    error2.setVisible(true);
                    safe = false;
                    break;
                }
            }
            if (safe && Integer.parseInt(txt_TotalWeight.getText()) + Integer.parseInt(txt_FinalWeight.getText()) != 100){
                JFrame error4 = new JFrame("error4");
                error4.setSize(200,200);
                JLabel error4Msg = new JLabel("term+final wt must be = 100");
                error4Msg.setBounds(0,50,200,100);
                error4Msg.setHorizontalAlignment(0);
                error4.add(error4Msg);
                error4.setVisible(true);
            }else if (safe){
                int numEnabled = 0;
                ArrayList<Integer> termGrades = new ArrayList<>();
                for (JTextField f : terms){
                    if (f.isEnabled()){
                        numEnabled++;
                        termGrades.add(Integer.parseInt(f.getText()));
                    }
                }
                int yay = 0;
                for (Integer ig : termGrades){
                    yay += ig;
                }
                double sum =  (double) yay /numEnabled;
                double finalWeight = Double.parseDouble(txt_FinalWeight.getText()) / 100.0;
                double requiredFinal = (Double.parseDouble(txt_DesiredGrade.getText()) - sum * (1 - finalWeight)) / finalWeight;
                answer.setText(requiredFinal + "");
                numEnabled = 0;
                yay = 0;
                termGrades.clear();
                sum = 0;
            }

        }

    }
    public void comboComboIWantCanes(){
        if (cmb_numTerms.getSelectedItem().equals(1)){
            lbl_term1.setEnabled(true);
            txt_term1.setEnabled(true);
           lbl_term2.setEnabled(false);
           txt_term2.setEnabled(false);
           lbl_term3.setEnabled(false);
           txt_term3.setEnabled(false);
           lbl_term4.setEnabled(false);
           txt_term4.setEnabled(false);
           lbl_term5.setEnabled(false);
           txt_term5.setEnabled(false);
        }
        if(cmb_numTerms.getSelectedItem().equals(2)){
            lbl_term1.setEnabled(true);
            txt_term1.setEnabled(true);
            lbl_term2.setEnabled(true);
            txt_term2.setEnabled(true);
            lbl_term3.setEnabled(false);
            txt_term3.setEnabled(false);
            lbl_term4.setEnabled(false);
            txt_term4.setEnabled(false);
            lbl_term5.setEnabled(false);
            txt_term5.setEnabled(false);
        }
        if(cmb_numTerms.getSelectedItem().equals(3)){
            lbl_term1.setEnabled(true);
            txt_term1.setEnabled(true);
            lbl_term2.setEnabled(true);
            txt_term2.setEnabled(true);
            lbl_term3.setEnabled(true);
            txt_term3.setEnabled(true);
            lbl_term4.setEnabled(false);
            txt_term4.setEnabled(false);
            lbl_term5.setEnabled(false);
            txt_term5.setEnabled(false);
        }
        if(cmb_numTerms.getSelectedItem().equals(4)){
            lbl_term1.setEnabled(true);
            txt_term1.setEnabled(true);
            lbl_term2.setEnabled(true);
            txt_term2.setEnabled(true);
            lbl_term3.setEnabled(true);
            txt_term3.setEnabled(true);
            lbl_term4.setEnabled(true);
            txt_term4.setEnabled(true);
            lbl_term5.setEnabled(false);
            txt_term5.setEnabled(false);
        }
        if(cmb_numTerms.getSelectedItem().equals(5)){
            lbl_term1.setEnabled(true);
            txt_term1.setEnabled(true);
            lbl_term2.setEnabled(true);
            txt_term2.setEnabled(true);
            lbl_term3.setEnabled(true);
            txt_term3.setEnabled(true);
            lbl_term4.setEnabled(true);
            txt_term4.setEnabled(true);
            lbl_term5.setEnabled(true);
            txt_term5.setEnabled(true);
        }
        for (JTextField j : terms){
            if (!j.isEnabled()){
                j.setText("");
            }
        }
    }
}

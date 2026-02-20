package FinalCalc;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class finalCalc extends JFrame {
    private JLabel lbl_TotalWeight = new JLabel("Total Term Weight:");
    private JTextField txt_TotalWeight = new JTextField();
    private JLabel lbl_FinalWeight = new JLabel("Final Weight:");
    private JTextField txt_FinalWeight = new JTextField();
    private JLabel lbl_numTerms = new JLabel("# of Terms:");
    private JComboBox<Integer> cmb_numTerms;
    private JLabel lbl_DesiredGrade = new JLabel("Grade Wanted:");
    private JTextField txt_DesiredGrade = new JTextField();
    private JLabel lbl_term1 = new JLabel("Term 1 Grade:");
    private JTextField txt_term1 = new JTextField();
    private JLabel lbl_term2 = new JLabel("Term 2 Grade:");
    private JTextField txt_term2 = new JTextField();
    private JLabel lbl_term3 = new JLabel("Term 3 Grade:");
    private JTextField txt_term3 = new JTextField();
    private JLabel lbl_term4 = new JLabel("Term 4 Grade:");
    private JTextField txt_term4 = new JTextField();
    private JLabel lbl_term5 = new JLabel("Term 5 Grade:");
    private JTextField txt_term5 = new JTextField();
    private JButton calculate = new JButton("Calculate");
    private JButton clear = new JButton("Clear");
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
        cmb_numTerms.setBounds(175,110,150,30);
        add(cmb_numTerms);
        txt_TotalWeight.setBounds(175,30,150,30);
        add(txt_TotalWeight);
        txt_FinalWeight.setBounds(175,70,150,30);
        add(txt_FinalWeight);
        txt_DesiredGrade.setBounds(175,150,150,30);
        add(txt_DesiredGrade);
        lbl_term1.setBounds(20,250,200,30);
        add(lbl_term1);
        lbl_term2.setBounds(20,290,200,30);
        add(lbl_term2);
        lbl_term3.setBounds(20,330,200,30);
        add(lbl_term3);
        lbl_term4.setBounds(20,370,200,30);
        add(lbl_term4);
        lbl_term5.setBounds(20,410,200,30);
        add(lbl_term5);


        setVisible(true);
    }
    public void comboComboIWantCanes(){
        if (cmb_numTerms.getSelectedItem().equals(1)){

        }
    }
}

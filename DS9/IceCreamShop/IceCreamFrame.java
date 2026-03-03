package IceCreamShop;

import javax.swing.*;

public class IceCreamFrame extends JFrame {
    private JLabel lbl_bases = new JLabel("Select your base");
    private JRadioButton rbtn_bowl = new JRadioButton("Bowl");
    private JRadioButton rbtn_waffleBowl = new JRadioButton("Waffle Bowl");
    private JRadioButton rbtn_waffleCone = new JRadioButton("Waffle Cone");
    private JRadioButton rbtn_chocoWaffleCone = new JRadioButton("Chocolate Waffle Cone");

    private JLabel lbl_flavors = new JLabel("Select your flavor");
    private JComboBox<String> flavors = new JComboBox();
    private JLabel lbl_scoops = new JLabel("Select your scoops");
    private JComboBox<Integer> scoops = new JComboBox<>();
    private JLabel lbl_toppings = new JLabel("Select your toppings");
    private JCheckBox chk_chocoSyrup = new JCheckBox("Chocolate Syrup");
    private JCheckBox chk_carSyrup = new JCheckBox("Caramel Syrup");
    private JCheckBox chk_eminem = new JCheckBox("M&M's");
    private JCheckBox chk_oreos = new JCheckBox("Oreos");
    private JCheckBox chk_pbCup = new JCheckBox("Peanut Butter Cup");
    private JCheckBox chk_chocoChip = new JCheckBox("Chocolate Chip");
    private JCheckBox chk_sprinkles = new JCheckBox("Sprinkles");
    private JTable creamTable = new JTable();
    private ButtonGroup baseGroup = new ButtonGroup();

    public IceCreamFrame(){
        super("Ice Cream Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(500,500);
        baseGroup.add(rbtn_bowl);
        baseGroup.add(rbtn_waffleBowl);
        baseGroup.add(rbtn_waffleCone);
        baseGroup.add(rbtn_chocoWaffleCone);
        lbl_bases.setBounds(25,20,100,30);
        add(lbl_bases);
        rbtn_bowl.setBounds(50,50,100,30);
        add(rbtn_bowl);
        rbtn_waffleBowl.setBounds(50,80,100,30);
        add(rbtn_waffleBowl);
        rbtn_waffleCone.setBounds(50,110,100,30);
        add(rbtn_waffleCone);
        rbtn_chocoWaffleCone.setBounds(50,140,200,30);
        add(rbtn_chocoWaffleCone);

        lbl_toppings.setBounds(250,20,200,30);
        add(lbl_toppings);
        chk_chocoSyrup.setBounds(275,50,100,10);
        chk_carSyrup.setBounds(275,60,100,10);
        chk_eminem.setBounds(275,70,100,10);
        chk_oreos.setBounds(275,80,100,10);
        chk_pbCup.setBounds(275,90,100,10);


        String[] plopFlavors = {"Vanilla", "Cookies and Cream", "Chocolate", "Butter Pecan", "Strawberry", "Chocolate Chip Cookie Dough", "Coffee", "Cinnamon"};
        flavors = new JComboBox<>(plopFlavors);
        Integer[] plopScoops = {1,2,3};
        scoops = new JComboBox<>(plopScoops);

        setVisible(true);
    }


}

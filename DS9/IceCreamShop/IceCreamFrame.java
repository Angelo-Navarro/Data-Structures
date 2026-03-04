package IceCreamShop;

import javax.swing.*;
import java.util.ArrayList;

public class IceCreamFrame extends JFrame {
    private JLabel lbl_bases = new JLabel("Select your base");
    private JRadioButton rbtn_bowl = new JRadioButton("Bowl (.50)");
    private JRadioButton rbtn_waffleBowl = new JRadioButton("Waffle Bowl (2.00)");
    private JRadioButton rbtn_waffleCone = new JRadioButton("Waffle Cone (2.00)");
    private JRadioButton rbtn_chocoWaffleCone = new JRadioButton("Chocolate Waffle Cone (3.50)");

    private JLabel lbl_flavors = new JLabel("Select your flavor");
    private JComboBox<String> flavors = new JComboBox();
    private JLabel lbl_scoops = new JLabel("Select your scoops");
    private JComboBox<String> scoops = new JComboBox<>();
    private JLabel lbl_toppings = new JLabel("Select your toppings");
    private JCheckBox chk_chocoSyrup = new JCheckBox("Chocolate Syrup (.75)");
    private JCheckBox chk_carSyrup = new JCheckBox("Caramel Syrup (.75)");
    private JCheckBox chk_eminem = new JCheckBox("M&M's (1.00)");
    private JCheckBox chk_oreos = new JCheckBox("Oreos (1.00)");
    private JCheckBox chk_pbCup = new JCheckBox("Peanut Butter Cup (1.25)");
    private JCheckBox chk_chocoChip = new JCheckBox("Chocolate Chip (1.00)");
    private JCheckBox chk_sprinkles = new JCheckBox("Sprinkles (.75)");
    private JTable creamTable = new JTable();
    private JScrollPane creamPane = new JScrollPane();
    private ButtonGroup baseGroup = new ButtonGroup();
    private ArrayList<String> columns = new ArrayList<>();
    private ArrayList<JCheckBox> toppings = new ArrayList<>();
    private JButton add = new JButton("Add");
    private JButton save = new JButton("Save");
    private JButton delete = new JButton("Delete");


    public IceCreamFrame(){
        super("Ice Cream Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(600,600);
        baseGroup.add(rbtn_bowl);
        baseGroup.add(rbtn_waffleBowl);
        baseGroup.add(rbtn_waffleCone);
        baseGroup.add(rbtn_chocoWaffleCone);
        lbl_bases.setBounds(25,20,100,30);
        add(lbl_bases);
        rbtn_bowl.setBounds(50,50,100,30);
        add(rbtn_bowl);
        rbtn_waffleBowl.setBounds(50,80,200,30);
        add(rbtn_waffleBowl);
        rbtn_waffleCone.setBounds(50,110,200,30);
        add(rbtn_waffleCone);
        rbtn_chocoWaffleCone.setBounds(50,140,200,30);
        add(rbtn_chocoWaffleCone);
        rbtn_bowl.setSelected(true);

        lbl_toppings.setBounds(250,20,200,30);
        add(lbl_toppings);
        chk_chocoSyrup.setBounds(275,50,200,15);
        add(chk_chocoSyrup);
        chk_carSyrup.setBounds(275,70,200,15);
        add(chk_carSyrup);
        chk_eminem.setBounds(275,90,100,15);
        add(chk_eminem);
        chk_oreos.setBounds(275,110,100,15);
        add(chk_oreos);
        chk_pbCup.setBounds(275,130,200,15);
        add(chk_pbCup);
        chk_chocoChip.setBounds(275,150,200,15);
        add(chk_chocoChip);
        chk_sprinkles.setBounds(275,170,200,15);
        add(chk_sprinkles);
        toppings.add(chk_chocoSyrup);
        toppings.add(chk_carSyrup);
        toppings.add(chk_eminem);
        toppings.add(chk_oreos);
        toppings.add(chk_pbCup);
        toppings.add(chk_chocoChip);
        toppings.add(chk_sprinkles);


        String[] plopFlavors = {"Vanilla", "Cookies and Cream", "Chocolate", "Butter Pecan", "Strawberry", "Chocolate Chip Cookie Dough", "Coffee", "Cinnamon"};
        flavors = new JComboBox<>(plopFlavors);
        lbl_flavors.setBounds(25,180,100,20);
        add(lbl_flavors);
        flavors.setBounds(25,200,225,30);
        add(flavors);
        String[] plopScoops = {"1 (3.00)", "2 (5.50)", "3 (7.00)"};
        scoops = new JComboBox<>(plopScoops);
        lbl_scoops.setBounds(25,240,200,20);
        add(lbl_scoops);
        scoops.setBounds(25,260,225,30);
        add(scoops);

        columns.add("Container");
        columns.add("Flavor");
        columns.add("# of Scoops");
        columns.add("Toppings");
        columns.add("Cost");

        creamTable = new JTable(new String[0][5], columns.toArray());
        //update creamrable
        creamPane = new JScrollPane(creamTable);
        creamPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        creamPane.setBounds(260,200,300,350);
        add(creamPane);

        add.setBounds(25,300,225,30);
        add(add);
        add.addActionListener(e -> addClicked());
        delete.setBounds(25,340,225,30);
        add(delete);
        delete.addActionListener(e -> deleteClicked());
        delete.setEnabled(false);

        setVisible(true);
    }
    public void addClicked(){
        String toppingz = "";
        for (JCheckBox c : toppings){
            if (c.isSelected()){
                toppingz += c.getText() + ",";
            }
        }
        creamItem itemAdded = new creamItem(baseGroup.getSelection() + "",toppingz, flavors.getSelectedItem() + "", scoops.getSelectedItem() + "", 1);
        System.out.print(itemAdded);
    }
    public void deleteClicked(){

    }


}

package IceCreamShop;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.text.DecimalFormat;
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
    private ArrayList<JRadioButton> bases = new ArrayList<>();
    private JButton add = new JButton("Add");
    private JButton save = new JButton("Save");
    private JButton delete = new JButton("Delete");
    private String [][] table;
    private ArrayList<creamItem> items = new ArrayList<>();

    private JLabel lbl_subTotal = new JLabel("Subtotal:");
    private JTextField txt_subTotal = new JTextField();
    private JLabel lbl_tax = new JLabel("Tax:");
    private JTextField txt_tax = new JTextField();
    private JLabel lbl_total = new JLabel("Total:");
    private JTextField txt_total = new JTextField();

    double sub_Total = 0;
    double tax = 0;
    double total = 0;

    private JLabel lbl_orderTable = new JLabel("Order Table:");
    public IceCreamFrame(){
        super("Ice Cream Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(600,700);
        baseGroup.add(rbtn_bowl);
        baseGroup.add(rbtn_waffleBowl);
        baseGroup.add(rbtn_waffleCone);
        baseGroup.add(rbtn_chocoWaffleCone);
        bases.add(rbtn_bowl);
        bases.add(rbtn_waffleBowl);
        bases.add(rbtn_waffleCone);
        bases.add(rbtn_chocoWaffleCone);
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

        table = new String[0][5];
        creamTable = new JTable(new javax.swing.table.DefaultTableModel(table, columns.toArray()) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        creamPane = new JScrollPane(creamTable);
        creamPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        creamPane.setBounds(25,380,525,275);
        add(creamPane);
        creamTable.setRowSelectionAllowed(true);
        creamTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        creamTable.getSelectionModel().addListSelectionListener( e -> selectionChange());

        add.setBounds(25,300,225,30);
        add(add);
        add.addActionListener(e -> addClicked());
        save.setBounds(25,300,225,30);
        add(save);
        save.addActionListener(e -> save());
        delete.setBounds(25,340,225,30);
        add(delete);
        delete.addActionListener(e -> deleteClicked());
        delete.setEnabled(false);

        lbl_subTotal.setBounds(260, 200, 100,30);
        add(lbl_subTotal);
        txt_subTotal.setBounds(350,200,100,30);
        add(txt_subTotal);
        txt_subTotal.setEditable(false);
        lbl_tax.setBounds(260,250,100,30);
        add(lbl_tax);
        txt_tax.setBounds(350,250,100,30);
        add(txt_tax);
        txt_tax.setEditable(false);
        lbl_total.setBounds(260,300,100,30);
        add(lbl_total);
        txt_total.setBounds(350,300,100,30);
        add(txt_total);
        txt_total.setEditable(false);

        lbl_orderTable.setBounds(260,350,100,30);
        add(lbl_orderTable);

        txt_tax.setHorizontalAlignment(JTextField.RIGHT);
        txt_total.setHorizontalAlignment(4);
        txt_subTotal.setHorizontalAlignment(4);

        setVisible(true);
    }
    public void setPrices(){
        sub_Total = 0;
        total = 0;
        tax = 0;
        for (creamItem cI : items){
            sub_Total += getPrice(cI.getBase(), cI.getToppings(), cI.getScoops());
        }
        tax = sub_Total * 0.0825;
        total = sub_Total + tax;
        DecimalFormat df = new DecimalFormat("#.##");
        txt_subTotal.setText(df.format(sub_Total));
        txt_tax.setText(df.format(tax));
        txt_total.setText(df.format(total));
    }
    public void save(){
        String toppingz = "";
        for (JCheckBox c : toppings){
            if (c.isSelected()){
                toppingz += c.getText() + ",";
            }
        }
        String base = "";
        for (JRadioButton r : bases){
            if (r.isSelected()){
                base = r.getText();
                break;
            }
        }
        creamItem saved = new creamItem(base ,toppingz, flavors.getSelectedItem() + "", scoops.getSelectedItem() + "", getPrice(base, toppingz, scoops.getSelectedItem() + ""));
        items.set(creamTable.getSelectedRow(), saved);
        updateTable();
        creamTable.clearSelection();
        defaultSettings();
    }
    public void selectionChange(){
        if (creamTable.getSelectedRow() == -1){
            delete.setEnabled(false);
            add.setEnabled(true);
            add.setVisible(true);
            save.setEnabled(false);
            save.setVisible(false);
        }else{
            delete.setEnabled(true);
            add.setEnabled(false);
            add.setVisible(false);
            save.setEnabled(true);
            save.setVisible(true);
            updates(items.get(creamTable.getSelectedRow()));
        }
    }
    public void addClicked(){
        String toppingz = "";
        for (JCheckBox c : toppings){
            if (c.isSelected()){
                toppingz += c.getText() + ",";
            }
        }
        String base = "";
        for (JRadioButton r : bases){
            if (r.isSelected()){
                base = r.getText();
                break;
            }
        }
        creamItem itemAdded = new creamItem(base ,toppingz, flavors.getSelectedItem() + "", scoops.getSelectedItem() + "", getPrice(base, toppingz, scoops.getSelectedItem() + ""));
        items.add(itemAdded);
        updateTable();
        defaultSettings();

    }
    public void updateTable() {
        String[][] goob = new String[items.size()][5];
        int r = 0;
        for (creamItem cI : items) {
            goob[r][0] = cI.getBase();
            goob[r][1] = cI.getFlavor();
            goob[r][2] = cI.getScoops();
            goob[r][3] = cI.getToppings();
            goob[r][4] = getPrice(cI.getBase(), cI.getToppings(), cI.getScoops()) + "";
            r++;
        }
        creamTable.setModel(new javax.swing.table.DefaultTableModel(goob, columns.toArray()));
        creamTable.setDragEnabled(false);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        creamTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        setPrices();
    }
    public void deleteClicked(){
        int row = creamTable.getSelectedRow();
        if (row != -1) {
            items.remove(row);
            updateTable();
        }
        creamTable.clearSelection();
        defaultSettings();
    }
    public double getPrice(String base, String toppings, String scoops){
        double subTotal = 0;
        if(base.equals("Bowl (.50)")){
            subTotal += .50;
        }
        if(base.equals("Waffle Bowl (2.00)") || base.equals("Waffle Cone (2.00)")){
            subTotal += 2.00;
        }
        if(base.equals("Chocolate Waffle Cone (3.50)")){
            subTotal += 3.50;
        }
        if (toppings.contains("Chocolate Syrup (.75)")){
            subTotal += .75;
        }
        if(toppings.contains("Caramel Syrup (.75)")){
            subTotal += .75;
        }
        if(toppings.contains("M&M's (1.00)")){
            subTotal += 1.00;
        }
        if(toppings.contains("Oreos (1.00)")){
            subTotal += 1.00;
        }
        if(toppings.contains("Peanut Butter Cup (1.25)")){
            subTotal += 1.25;
        }
        if(toppings.contains("Chocolate Chip (1.00)")){
            subTotal += 1.00;
        }
        if(toppings.contains("Sprinkles (.75)")){
            subTotal += .75;
        }
        if(scoops.equals("1 (3.00)")){
            subTotal += 3.00;
        }
        if(scoops.equals("2 (5.50)")){
            subTotal += 5.50;
        }
        if(scoops.equals("3 (7.00)")){
            subTotal += 7.00;
        }
        return subTotal;
    }
    public void defaultSettings(){
        for (JRadioButton rb : bases){
            rb.setSelected(false);
        }
        rbtn_bowl.setSelected(true);
        for(JCheckBox chk : toppings){
            chk.setSelected(false);
        }
        scoops.setSelectedIndex(0);
        flavors.setSelectedIndex(0);
    }
    public void updates(creamItem item){
        defaultSettings();
        if (item.getBase().equals("Waffle Bowl (2.00)")){
            rbtn_bowl.setSelected(false);
            rbtn_waffleBowl.setSelected(true);
        }
        if(item.getBase().equals("Waffle Cone (2.00)")){
            rbtn_bowl.setSelected(false);
            rbtn_waffleCone.setSelected(true);
        }
        if(item.getBase().equals("Chocolate Waffle Cone (3.50)")){
            rbtn_bowl.setSelected(false);
            rbtn_chocoWaffleCone.setSelected(true);
        }
        if(item.getScoops().equals("1 (3.00)")){
           scoops.setSelectedIndex(0);
        }
        if(item.getScoops().equals("2 (5.50)")){
            scoops.setSelectedIndex(1);
        }
        if(item.getScoops().equals("3 (7.00)")){
            scoops.setSelectedIndex(2);
        }
        String[] toppingArray = item.getToppings().split(",");
        for (String topping : toppingArray) {
            if (topping.equals("Chocolate Syrup (.75)")) {
                chk_chocoSyrup.setSelected(true);
            }
            if (topping.equals("Caramel Syrup (.75)")) {
                chk_carSyrup.setSelected(true);
            }
            if (topping.equals("M&M's (1.00)")) {
                chk_eminem.setSelected(true);
            }
            if (topping.equals("Oreos (1.00)")) {
                chk_oreos.setSelected(true);
            }
            if (topping.equals("Peanut Butter Cup (1.25)")) {
                chk_pbCup.setSelected(true);
            }
            if (topping.equals("Chocolate Chip (1.00)")) {
                chk_chocoChip.setSelected(true);
            }
            if (topping.equals("Sprinkles (.75)")) {
                chk_sprinkles.setSelected(true);
            }
        }
        if(item.getFlavor().equals("Cookies and Cream")){
            flavors.setSelectedIndex(1);
        }
        if(item.getFlavor().equals("Chocolate")){
            flavors.setSelectedIndex(2);
        }
        if(item.getFlavor().equals("Butter Pecan")){
            flavors.setSelectedIndex(3);
        }
        if(item.getFlavor().equals("Strawberry")){
            flavors.setSelectedIndex(4);
        }
        if(item.getFlavor().equals("Chocolate Chip Cookie Dough")){
            flavors.setSelectedIndex(5);
        }
        if(item.getFlavor().equals("Coffee")){
            flavors.setSelectedIndex(6);
        }
        if(item.getFlavor().equals("Cinnamon")){
            flavors.setSelectedIndex(7);
        }
    }
}

package Restaurant;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class restFrame extends JFrame {
    //Onion Rings, Nuggets, Mozzarella Sticks, Wings, Chips, Fries, Burger, Double Burger, Bacon Burger, Fried Chicken, Chicken Tenders, Veggie Burger, Chicken Wrap, Meatball Sub, Pizza, Taco, grilled Cheese, eggs and bacon, orange ice cream, orange milkshake, brownie, cookie



    Font monoSpaced = new Font("Monospaced", Font.BOLD, 50);
    JMenuBar menuBar = new JMenuBar();
    JMenu menuMenu = new JMenu("Menu");
    JMenu menuCart = new JMenu("View Cart");
    JMenuItem homeItem = new JMenuItem("Home");
    JMenuItem appetizerItem = new JMenuItem("Appetizers");
    JMenuItem entreeItem = new JMenuItem("Entrees");
    JMenuItem dessertItem = new JMenuItem("Desserts");
    JMenuItem cartItem = new JMenuItem ("Check Out");
    ArrayList<RestaurantFood> cartItems = new ArrayList<>();
    Color orange = new Color(247, 176, 10);
    Color grey = new Color(93, 101, 110);
    public restFrame(){
        super("Restaurant - Home Page");
        menuMenu.add(homeItem);
        menuMenu.add(appetizerItem);
        menuMenu.add(entreeItem);
        menuMenu.add(dessertItem);
        menuCart.add(cartItem);
        menuBar.add(menuMenu);
        menuBar.add(menuCart);
        setSize(800,600);
        setLayout(null);
        super.setJMenuBar(menuBar);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        homePanel();
        //appetizer panel
        JLabel app_label = new JLabel("Appetizers");
        app_label.setFont(monoSpaced);
        JPanel appetizerPanel = new JPanel();
        appetizerPanel.setLayout(null);
        appetizerPanel.setPreferredSize(new Dimension(800, 1950));
        JScrollPane scr_app = new JScrollPane(appetizerPanel);
        scr_app.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);   //6 appetizers, 12 entrees, 4 desserts
        appetizerPanel.setBackground(new Color(9, 122, 20));
        app_label.setBounds(0,0,800,50);
        app_label.setHorizontalAlignment(JLabel.CENTER);
        appetizerPanel.add(app_label);
        //appetizer items
        RestaurantFood appetizerTest1 = new RestaurantFood("Onion Rings", "Amazing delicious Union Rings, Favorite of our very own Spiffo!", 3, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\OnionRings.jpg");
        JPanel app_panel1 = appetizerTest1.RestaurantPanel();
        app_panel1.setBounds(35, 50, 700, 250);
        app_panel1.setBackground(orange);
        appetizerPanel.add(app_panel1);
        RestaurantFood appetizerTest2 = new RestaurantFood("Spiffo Nugs", "Spiffo Nugs! 100% totally organic chicken breast nuggets with a panko crust, courtesy of the one and only Spiffo!", 4, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\ChickenNuggets.jpg");
        JPanel app_panel2 = appetizerTest2.RestaurantPanel();
        app_panel2.setBounds(35, 350, 700, 250);
        app_panel2.setBackground(grey);
        appetizerPanel.add(app_panel2);
        RestaurantFood appetizerTest3 = new RestaurantFood("Mozza stix", "6 Mozzarella sticks. Served with Marinara sauce.", 5, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\MozzarellaStix.jpg");
        JPanel app_panel3 = appetizerTest3.RestaurantPanel();
        app_panel3.setBounds(35,650,700,250);
        app_panel3.setBackground(orange);
        appetizerPanel.add(app_panel3);
        RestaurantFood appetizerTest4 = new RestaurantFood("Spiffo Wings", "8 ethically, no, super ethically sourced wings. Served with a sauce of your choice", 10, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Wings.jpg");
        JPanel app_panel4 = appetizerTest4.RestaurantPanel();
        app_panel4.setBounds(35,950,700,250);
        app_panel4.setBackground(grey);
        appetizerPanel.add(app_panel4);
        RestaurantFood appetizerTest5 = new RestaurantFood("Nacho Chips", "1 whole bowl of nacho chips, served with the spiffo specialty salsa and guacamole", 2, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Chips.jpg");
        JPanel app_panel5 = appetizerTest5.RestaurantPanel();
        app_panel5.setBounds(35,1250,700,250);
        app_panel5.setBackground(orange);
        appetizerPanel.add(app_panel5);
        RestaurantFood appetizerTest6 = new RestaurantFood("Spiffo Fries", "Some potato Fries, special spiffo seasoning ALWAYS added, never ask to not have it or else.", 2, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Fries.jpg");
        JPanel app_panel6 = appetizerTest6.RestaurantPanel();
        app_panel6.setBounds(35,1550,700,250);
        app_panel6.setBackground(grey);
        appetizerPanel.add(app_panel6);
        cartItems.add(appetizerTest1);
        cartItems.add(appetizerTest2);
        cartItems.add(appetizerTest3);
        cartItems.add(appetizerTest4);
        cartItems.add(appetizerTest5);
        cartItems.add(appetizerTest6);

        //Entree Panel
        JLabel ent_label = new JLabel("Entrees  -  Burgers");
        ent_label.setFont(monoSpaced);
        JPanel entreePanel = new JPanel();
        entreePanel.setLayout(null);
        entreePanel.setPreferredSize(new Dimension(800, 3750));
        JScrollPane scr_ent = new JScrollPane(entreePanel);
        scr_ent.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);   //6 appetizers, 12 entrees, 4 desserts
        entreePanel.setBackground(new Color(230, 215, 14));
        ent_label.setBounds(0,0,800,50);
        ent_label.setHorizontalAlignment(JLabel.CENTER);
        entreePanel.add(ent_label);
        //Entree items: Burgers, Chicken, Sandwiches, Breakfast, extra
        RestaurantFood entreeTest1 = new RestaurantFood("Spiffo Burger", "The one that started it all. One classic Spiffo Burger with or without cheese, with our special burger spread!", 12, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Burger.jpg");
        JPanel ent_panel1 = entreeTest1.RestaurantPanel();
        ent_panel1.setBounds(35,50,700,250);
        ent_panel1.setBackground(grey);
        entreePanel.add(ent_panel1);
        RestaurantFood entreeTest2 = new RestaurantFood("Double Spiffo Burger", "Spiffo burger so good you wish you had it twice? Well now you can!", 14, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\DoubleBurger.jpg");
        JPanel ent_panel2 = entreeTest2.RestaurantPanel();
        ent_panel2.setBounds(35,350,700,250);
        ent_panel2.setBackground(orange);
        entreePanel.add(ent_panel2);
        RestaurantFood entreeTest3 = new RestaurantFood("Spiffo Bacon Burger", "Spiffo Burger with Bacon smashed between 2 deluxe brioche buns. Exquisite!", 15, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\BaconBurger.jpg");
        JPanel ent_panel3 = entreeTest3.RestaurantPanel();
        ent_panel3.setBounds(35,650,700,250);
        ent_panel3.setBackground(grey);
        entreePanel.add(ent_panel3);
        RestaurantFood entreeTest4 = new RestaurantFood("Spiffo Veggie Burger", "Can't even tell it's fake! Unless you want it to", 17, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\VeggieBurger.jpg");
        JPanel ent_panel4 = entreeTest4.RestaurantPanel(); //"Spiffo Veggie Burger", "Can't even tell it's fake! Unless you want it to", 17, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\VeggieBurger.jpg"
        ent_panel4.setBounds(35,950,700,250);
        ent_panel4.setBackground(orange);
        entreePanel.add(ent_panel4);
        JLabel cheeken = new JLabel("Chicken");
        cheeken.setFont(monoSpaced);
        cheeken.setBounds(35,1200,300,50);
        entreePanel.add(cheeken);
        RestaurantFood entreeTest5 = new RestaurantFood("Spiffo Fingers", "Don't worry these aren't his actual fingers. 8 pcs of crunchy-licious goodness served on a bed of fries", 13, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\ChickenTendies.jpg");
        JPanel ent_panel5 = entreeTest5.RestaurantPanel();
        ent_panel5.setBounds(35,1250,700,250);
        ent_panel5.setBackground(grey);
        entreePanel.add(ent_panel5);
        RestaurantFood entreeTest6 = new RestaurantFood("Southern Fried Chicken", "Did you know Spiffo loves the south? Well now you can understand his passion through our very own southern fried Chicken!! 6 pcs.", 16, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\FriedChicken.jpg");
        JPanel ent_panel6 = entreeTest6.RestaurantPanel();
        ent_panel6.setBounds(35,1550,700,250);
        ent_panel6.setBackground(orange);
        entreePanel.add(ent_panel6);
        JLabel sandwich = new JLabel("Sandwiches + Wraps");
        sandwich.setFont(monoSpaced);
        sandwich.setBounds(35,1800,700,50);
        entreePanel.add(sandwich);
        RestaurantFood entreeTest7 = new RestaurantFood("Spiffo Wrap", "Grilled Chicken Wrap with signature Spiffo sauce and all the necessary greens", 18, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Wrap.jpg");
        JPanel ent_panel7 = entreeTest7.RestaurantPanel();
        ent_panel7.setBounds(35,1850,700,250);
        ent_panel7.setBackground(grey);
        entreePanel.add(ent_panel7);
        RestaurantFood entreeTest8 = new RestaurantFood("Spiffo sub", "A spiffo Classic! a meatball sub smothered in spiffo sauce", 20, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\MeatBallSub.jpg");
        JPanel ent_panel8 = entreeTest8.RestaurantPanel();
        ent_panel8.setBounds(35,2150,700,250);
        ent_panel8.setBackground(orange);
        entreePanel.add(ent_panel8);
        JLabel misc = new JLabel("Miscellaneous Yummies!");
        misc.setFont(monoSpaced);
        misc.setBounds(35,2400,700,50);
        entreePanel.add(misc);
        RestaurantFood entreeTest9 = new RestaurantFood("Spiffo pizza", "think pizza but instead of tomato sauce it's Spiffo sauce! trust me it tastes good!", 15, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Pizza.jpg");
        JPanel ent_panel9 = entreeTest9.RestaurantPanel();
        ent_panel9.setBounds(35,2450,700,250);
        ent_panel9.setBackground(grey);
        entreePanel.add(ent_panel9);
        RestaurantFood entreeTest10 = new RestaurantFood("Spiffo Taco", "Ground beef hardshell taco with, you guessed it, SPIFFO SAUCE!!!", 10, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Taco.jpg");
        JPanel ent_panel10 = entreeTest10.RestaurantPanel();
        ent_panel10.setBounds(35,2750,700,250);
        ent_panel10.setBackground(orange);
        entreePanel.add(ent_panel10);
        JLabel breakFast = new JLabel("Breakfast");
        breakFast.setFont(monoSpaced);
        breakFast.setBounds(35,3000,300,50);
        entreePanel.add(breakFast);
        RestaurantFood entreeTest11 = new RestaurantFood("Spiffo grilled cheese", "A simple grilled cheese the whole family will love!", 8, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\GrilledCheese.jpg");
        JPanel ent_panel11 = entreeTest11.RestaurantPanel();
        ent_panel11.setBounds(35,3050,700,250);
        ent_panel11.setBackground(grey);
        entreePanel.add(ent_panel11);
        RestaurantFood entreeTest12 = new RestaurantFood("Spiffo eggs and sausage", "Spiffo does not car whether or not its 6 in the morning or 8 in the evening, breakfast is all day 24/7 here!", 11, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Egg&Sausage.jpg");
        JPanel ent_panel12 = entreeTest12.RestaurantPanel();
        ent_panel12.setBounds(35,3350,700,250);
        ent_panel12.setBackground(orange);
        entreePanel.add(ent_panel12);
        cartItems.add(entreeTest1);
        cartItems.add(entreeTest2);
        cartItems.add(entreeTest3);
        cartItems.add(entreeTest4);
        cartItems.add(entreeTest5);
        cartItems.add(entreeTest6);
        cartItems.add(entreeTest7);
        cartItems.add(entreeTest8);
        cartItems.add(entreeTest9);
        cartItems.add(entreeTest10);
        cartItems.add(entreeTest11);
        cartItems.add(entreeTest12);
        //Dessert Panel
        JLabel des_label = new JLabel("Desserts");
        des_label.setFont(monoSpaced);
        JPanel dessertPanel = new JPanel();
        dessertPanel.setLayout(null);
        dessertPanel.setPreferredSize(new Dimension(800, 1350));
        JScrollPane scr_des = new JScrollPane(dessertPanel);
        scr_des.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);   //6 appetizers, 12 entrees, 4 desserts
        dessertPanel.setBackground(new Color(5, 134, 255));
        des_label.setBounds(0,0,800,50);
        des_label.setHorizontalAlignment(JLabel.CENTER);
        dessertPanel.add(des_label);
        //Dessert items
        RestaurantFood dessertTest1 = new RestaurantFood("Spiffo ice cream","Orange cream flavored ice cream served on a cone",7, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\OrangeIceCream.jpg");
        JPanel des_panel1 = dessertTest1.RestaurantPanel();
        des_panel1.setBounds(35,50,700,250);
        des_panel1.setBackground(orange);
        dessertPanel.add(des_panel1);
        RestaurantFood dessertTest2 = new RestaurantFood("Spiffo Brownie","Delcious fudge brownie. Crispy edges, gooey center, just how we like it!",7, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Brownie.jpg");
        JPanel des_panel2 = dessertTest2.RestaurantPanel();
        des_panel2.setBounds(35,350,700,250);
        des_panel2.setBackground(grey);
        dessertPanel.add(des_panel2);
        RestaurantFood dessertTest3 = new RestaurantFood("Spiffo Cookie","Large Chocolate Chip cookie",7, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\Cookies.jpg");
        JPanel des_panel3 = dessertTest3.RestaurantPanel();
        des_panel3.setBounds(35,650,700,250);
        des_panel3.setBackground(orange);
        dessertPanel.add(des_panel3);
        RestaurantFood dessertTest4 = new RestaurantFood("Spiffo MilkShake","Orange flavored milkshake with sprinkles and powdered sugar",7, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\OrangeMilkShake.jpg");
        JPanel des_panel4 = dessertTest4.RestaurantPanel();
        des_panel4.setBounds(35,950,700,250);
        des_panel4.setBackground(grey);
        dessertPanel.add(des_panel4);
        cartItems.add(dessertTest1);
        cartItems.add(dessertTest2);
        cartItems.add(dessertTest3);
        cartItems.add(dessertTest4);

        //action listeners
        homeItem.addActionListener(e -> homePanel());
        appetizerItem.addActionListener(e -> setPanel(scr_app));
        entreeItem.addActionListener(e->setPanel(scr_ent));
        dessertItem.addActionListener(e->setPanel(scr_des));
        cartItem.addActionListener(e->cartPanel());
        setVisible(true);
    }
    public void setPanel(JScrollPane scrollPane){
        setContentPane(scrollPane);
        revalidate();
        repaint();
    }
    public void homePanel(){
        JPanel welcomePanel = new JPanel();
        welcomePanel.setSize(800,600);
        welcomePanel.setBackground(new Color(235, 123, 12));
        welcomePanel.setLayout(null);
        JLabel lbl_welcome = new JLabel("Welcome to Spiffo's!");
        Font welcomeFont = new Font (monoSpaced.getName(), monoSpaced.getStyle(), 50);
        lbl_welcome.setFont(welcomeFont);
        lbl_welcome.setBounds(75,0,800,200);
        welcomePanel.add(lbl_welcome);
        //ImageIcon icon = new ImageIcon("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS9\\rsrc\\download.jpg");
        ImageIcon icon = new ImageIcon("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\download.jpg");
        JLabel spiffo = new JLabel(icon);
        spiffo.setBounds(200,150,300,300);
        welcomePanel.add(spiffo);
        super.setContentPane(welcomePanel);
    }
    public void cartPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setPreferredSize(new Dimension(800, 800));
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        String[] columns = {"Item Name", "Quantity", "Cost", "Extended Cost"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBounds(50, 20, 700, 200);
        mainPanel.add(tableScroll);
        double subtotal = 0;
        for (RestaurantFood item : cartItems) {
            int qty = item.getQuantity();
            if (qty > 0) {
                double cost = item.getTotalPrice() / qty;
                double extended = item.getTotalPrice();

                model.addRow(new Object[]{
                        item.getName(),
                        qty,
                        cost,
                        extended
                });

                subtotal += extended;
            }
        }
        JLabel tipLabel = new JLabel("Tip %:");
        tipLabel.setBounds(50, 250, 100, 30);
        mainPanel.add(tipLabel);
        JTextField tipField = new JTextField();
        tipField.setBounds(120, 250, 100, 30);
        mainPanel.add(tipField);
        DecimalFormat df = new DecimalFormat("#.##");
        JLabel subLabel = new JLabel("Subtotal: $" + df.format(subtotal));
        subLabel.setBounds(50, 300, 300, 30);
        mainPanel.add(subLabel);
        double taxRate = 0.0825;
        double tax = subtotal * taxRate;
        JLabel taxLabel = new JLabel("Tax: $" + df.format(tax));
        taxLabel.setBounds(50, 330, 300, 30);
        mainPanel.add(taxLabel);
        JLabel tipAmtLabel = new JLabel("Tip: $0.00");
        tipAmtLabel.setBounds(50, 360, 300, 30);
        mainPanel.add(tipAmtLabel);
        JLabel totalLabel = new JLabel("Total: $" + df.format(subtotal + tax));
        totalLabel.setBounds(50, 390, 300, 30);
        mainPanel.add(totalLabel);
        final double finalSubtotal = subtotal;
        final double finalTax = tax;
        tipField.addActionListener(e -> {
            int tipPercent = 0;
            try {
                tipPercent = Integer.parseInt(tipField.getText());
            } catch (Exception ignored) {}

            double tip = finalSubtotal * tipPercent / 100.0;
            double newTotal = finalSubtotal + finalTax + tip;

            tipAmtLabel.setText("Tip: $" + df.format(tip));
            totalLabel.setText("Total: $" + df.format(newTotal));
        });
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        table.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
        setContentPane(scrollPane);
        revalidate();
        repaint();
    }
}

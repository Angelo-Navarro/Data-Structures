package Restaurant;

import javax.swing.*;
import java.awt.*;

public class restFrame extends JFrame {
    Font Dialog = new Font("Dialog", Font.PLAIN, 14);
    Font dialogInput = new Font("DialogInput", Font.PLAIN, 12);
    Font monoSpaced = new Font("Monospaced", Font.BOLD, 10);
    Font serif = new Font("Serif", Font.ITALIC, 18);
    Font sansSerif = new Font("SansSerif", Font.BOLD, 18);

    JMenuBar menuBar = new JMenuBar();
    JMenu menuMenu = new JMenu("Menu");
    JMenu menuCart = new JMenu("View Cart");
    JMenuItem homeItem = new JMenuItem("Home");
    JMenuItem appetizerItem = new JMenuItem("Appetizers");
    JMenuItem entreeItem = new JMenuItem("Entrees");
    JMenuItem dessertItem = new JMenuItem("Desserts");
    JMenuItem cartItem = new JMenuItem ("Check Out");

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
        homeItem.addActionListener(e -> homePanel());
        appetizerItem.addActionListener(e -> appetizerPanel());

        setVisible(true);
    }
    public void appetizerPanel(){
        JPanel appetizerPanel = new JPanel();
        JScrollPane scr_app = new JScrollPane();
        appetizerPanel.setPreferredSize(new Dimension(800,600));
        scr_app = new JScrollPane(appetizerPanel);
        scr_app.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        appetizerPanel.setBackground(new Color(9, 122, 20));
        appetizerPanel.setLayout(null);
        RestaurantFood appetizerTest1 = new RestaurantFood("appetizer", "amazing yummy scrumptuous yummy yummy yummy", 20.00, "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\adamSandlar.jpg");
        appetizerPanel.add(appetizerTest1.RestaurantPanel());
        super.setContentPane(scr_app);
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
        //"C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\download.jpg"
        ImageIcon icon = new ImageIcon("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\rsrc\\download.jpg");
        JLabel spiffo = new JLabel(icon);
        spiffo.setBounds(200,150,300,300);
        welcomePanel.add(spiffo);
        super.setContentPane(welcomePanel);
    }
}

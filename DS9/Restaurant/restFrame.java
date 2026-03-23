package Restaurant;

import javax.swing.*;

public class restFrame extends JFrame {
    private JMenuBar menuBar = new JMenuBar();
    private JTabbedPane tabbedPane;

    private JMenu menuMenu = new JMenu("Menu");
    private JMenu checkOutMenu = new JMenu("Check Out");

    private JMenuItem appetizerItem = new JMenuItem("Appetizers");
    private JMenuItem entreeItem = new JMenuItem("Entrees");
    private JMenuItem dessertItem = new JMenuItem("Desserts");

    private JMenuItem viewCartItem = new JMenuItem("View Cart");
    public restFrame(){
        super("Restaurant");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tabbedPane = new JTabbedPane();
        add(tabbedPane);
        menuMenu.add(appetizerItem);
        menuMenu.add(entreeItem);
        menuMenu.add(dessertItem);
        checkOutMenu.add(viewCartItem);
        menuBar.add()

        setVisible(true);
    }
    public void appetizerFrame(){

    }
    public void entreeFrame(){

    }
    public void dessertFrame(){

    }
    public void cartFrame(){

    }

}

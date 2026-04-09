package wumbusWrld;

import javax.swing.*;

public class WumpusFrame extends JFrame {
    WumpusPanel gamePanel = new WumpusPanel();
    public WumpusFrame() {
        super("Wumpus World!");
        setSize(500,800);
        setLayout(null);
        add(new WumpusPanel());


        setVisible(true);
    }

}

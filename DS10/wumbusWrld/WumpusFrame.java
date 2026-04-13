package wumbusWrld;

import javax.swing.*;

public class WumpusFrame extends JFrame {
    WumpusPanel gamePanel = new WumpusPanel();
    public WumpusFrame() {
        super("Wumpus World!");
        setSize(500,800);
        setLayout(null);
        WumpusPanel panel = new WumpusPanel();
        panel.setBounds(0,0,500,500);
        panel.setLayout(null);
        panel.setVisible(true);
        JPanel notif = panel.notifPanel();
        add(notif);
        add(panel);


        setVisible(true);
        panel.requestFocusInWindow();
    }

}

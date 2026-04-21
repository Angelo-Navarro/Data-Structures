package Puzzle;

import wumbusWrld.WumpusPanel;

import javax.swing.*;
import java.awt.*;

public class PuzzleFrame extends JFrame {
    public PuzzleFrame(){
        super("Puzzle");
        setLayout(null);
        setSize(1000,1000);
        PuzzlePanels panel = new PuzzlePanels();
        panel.setLayout(null);
        panel.setBounds(0,0,1000,1000);

        panel.setVisible(true);
        add(panel);



        setVisible(true);
    }
}

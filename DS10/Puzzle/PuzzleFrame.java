package Puzzle;

import wumbusWrld.WumpusPanel;

import javax.swing.*;
import java.awt.*;

public class PuzzleFrame extends JFrame {
    JButton btn_newGame = new JButton("New Button");
    public PuzzleFrame(){
        super("Puzzle");
        setBackground(Color.CYAN);
        setLayout(null);
        setSize(1000,1000);
        PuzzlePanels panel = new PuzzlePanels();
        panel.setLayout(null);
        panel.setBounds(100,100,800,700);
        panel.setBackground(Color.BLACK);
        panel.setVisible(true);
        add(panel);
        btn_newGame.setBounds(0,0,100,100);
        btn_newGame.addActionListener(e -> reDo(panel));
        add(btn_newGame);



        setVisible(true);
    }
    public void reDo(PuzzlePanels panel){
        panel.reset();
        panel.repaint();

    }
}

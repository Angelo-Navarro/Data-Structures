package Puzzle;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class PuzzlePanels extends JPanel implements MouseListener {
    private BufferedImage one;
    {
        try {
            one = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\1.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_one = new JLabel((Icon) one);
    private BufferedImage two;
    {
        try {
            two = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\2.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //private JLabel lbl_two = new JLabel((Icon) two);
    private BufferedImage three;
    {
        try {
            three = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\3.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_three = new JLabel((Icon) three);
    private BufferedImage four;
    {
        try {
            four = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\4.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_four = new JLabel((Icon) four);
    private BufferedImage five;
    {
        try {
            five = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\5.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_five = new JLabel((Icon) five);
    private BufferedImage six;
    {
        try {
            six = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\6.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_six = new JLabel((Icon) six);
    private BufferedImage seven;
    {
        try {
            seven = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\7.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_seven = new JLabel((Icon) seven);
    private BufferedImage eight;
    {
        try {
            eight = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\8.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_eight = new JLabel((Icon) eight);
    private BufferedImage nine;
    {
        try {
            nine = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\9.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_nine = new JLabel((Icon) nine);
    private BufferedImage ten;
    {
        try {
            ten = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\10.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_ten = new JLabel((Icon) ten);
    private BufferedImage eleven;
    {
        try {
            eleven = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\11.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_eleven = new JLabel((Icon) eleven);
    private BufferedImage twelve;
    {
        try {
            twelve = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\12.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_twelve = new JLabel((Icon) twelve);
    private BufferedImage thirteen;
    {
        try {
            thirteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\13.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_thirteen = new JLabel((Icon) thirteen);
    private BufferedImage fourteen;
    {
        try {
            fourteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\14.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_fourteen = new JLabel((Icon) fourteen);
    private BufferedImage fifteen;
    {
        try {
            fifteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\15.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_fifteen = new JLabel((Icon) fifteen);
    private BufferedImage empty;
    {
        try {
            empty = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\Empty.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_empty = new JLabel((Icon) empty);
    private JLabel lbl_moves = new JLabel("Moves: ");
    private JPanel movesPanel = new JPanel();
    private ArrayList<BufferedImage> labels = new ArrayList<>();
    PuzzleMap map = new PuzzleMap();
    Tile[][] layout;
    private int counter;
    public PuzzlePanels(){
        setLayout(null);
        addMouseListener(this);
        setFocusable(true);
        setBackground(Color.MAGENTA);
        lbl_moves.setBounds(0,0,100,100);
        lbl_moves.setForeground(Color.GREEN);
        movesPanel.setBounds(0,0,200,100);
        movesPanel.setLayout(null);
        movesPanel.add(lbl_moves);
        movesPanel.setVisible(true);
        add(movesPanel);
        reset();
        labels.add(one);
        labels.add(two);
        labels.add(three);
        labels.add(four);
        labels.add(five);
        labels.add(six);
        labels.add(seven);
        labels.add(eight);
        labels.add(nine);
        labels.add(ten);
        labels.add(eleven);
        labels.add(twelve);
        labels.add(thirteen);
        labels.add(fourteen);
        labels.add(fifteen);
        labels.add(empty);
        repaint();
        setVisible(true);
    }
    public void reset(){
        map = new PuzzleMap();
        layout = map.getLayout();
        repaint();
    }
    public void paint(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(0,0,getWidth(),getHeight());
        g.setColor(Color.GREEN);
        g.drawString(("Moves: " + counter), 700,100);
        int x = 75;
        int y = 200;
        for (int r = 0;  r < layout.length; r++ ){
            for (int c = 0; c < layout[0].length; c++){
                for (int z = 0; z < 16; z++){
                    if (layout[r][c].getNum() == -1){
                        g.drawImage (empty, x,y,null);
                    }
                    if (layout[r][c].getNum()-1 == z){
                        g.drawImage(labels.get(z),x,y,null);
                    }
                }
                x += 200;
            }
            x = 75;
            y += 170;
        }
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        int r = -1;
        int c = -1;
        if ((x > 75 && x < 275) && (y > 200 && y < 370)){ //top left
            r = 0;
            c = 0;
            map.moveThings(r,c);
        }
        counter++;
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}

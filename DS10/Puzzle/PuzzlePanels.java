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
            //one = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\1.jpg"));
            one = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\1.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_one = new JLabel((Icon) one);
    private BufferedImage two;
    {
        try {
           // two = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\2.jpg"));
            two = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\2.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //private JLabel lbl_two = new JLabel((Icon) two);
    private BufferedImage three;
    {
        try {
            //three = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\3.jpg"));
            three = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\3.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_three = new JLabel((Icon) three);
    private BufferedImage four;
    {
        try {
            //four = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\4.jpg"));
            four = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\4.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_four = new JLabel((Icon) four);
    private BufferedImage five;
    {
        try {
            //five = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\5.jpg"));
            five = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\5.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_five = new JLabel((Icon) five);
    private BufferedImage six;
    {
        try {
           // six = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\6.jpg"));
            six = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\6.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_six = new JLabel((Icon) six);
    private BufferedImage seven;
    {
        try {
           // seven = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\7.jpg"));
            seven = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\7.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_seven = new JLabel((Icon) seven);
    private BufferedImage eight;
    {
        try {
           // eight = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\8.jpg"));
            eight = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\8.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_eight = new JLabel((Icon) eight);
    private BufferedImage nine;
    {
        try {
           // nine = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\9.jpg"));
            nine = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\9.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_nine = new JLabel((Icon) nine);
    private BufferedImage ten;
    {
        try {
            //ten = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\10.jpg"));
            ten = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\10.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_ten = new JLabel((Icon) ten);
    private BufferedImage eleven;
    {
        try {
            //eleven = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\11.jpg"));
            eleven = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\11.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_eleven = new JLabel((Icon) eleven);
    private BufferedImage twelve;
    {
        try {
           // twelve = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\12.jpg"));
            twelve = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\12.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_twelve = new JLabel((Icon) twelve);
    private BufferedImage thirteen;
    {
        try {
           // thirteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\13.jpg"));
            thirteen = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\13.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_thirteen = new JLabel((Icon) thirteen);
    private BufferedImage fourteen;
    {
        try {
           // fourteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\14.jpg"));
            fourteen = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\14.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   // private JLabel lbl_fourteen = new JLabel((Icon) fourteen);
    private BufferedImage fifteen;
    {
        try {
          //  fifteen = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\15.jpg"));
            fifteen = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\15.jpg")); //for at home
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
  //  private JLabel lbl_fifteen = new JLabel((Icon) fifteen);
    private BufferedImage empty;
    {
        try {
           // empty = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\Empty.jpg"));
            empty = ImageIO.read(new File("C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS10\\PuzzleRsrc\\Empty.jpg")); //for at home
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
    private int status;
    private final int PLAYING = 0;
    private final int WON = 1;
    private boolean showNumbers = true;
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
        status = PLAYING;
        counter = 0;
        repaint();
    }
    public void paint(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(0,0,getWidth(),getHeight());
        g.setColor(Color.GREEN);
        g.drawString(("Moves: " + counter), 700,100);
        g.setColor(Color.MAGENTA);
        g.fillRect(10,10,150,100);
        g.setColor(Color.GREEN);
        g.drawString("New Game", 20,55);
        int toggleX = 300;
        int toggleY = 50;
        int w = 200;
        int h = 50;
        g.setColor(Color.DARK_GRAY);
        g.fillRect(toggleX, toggleY, w, h);
        g.setColor(Color.WHITE);
        g.drawString("Numbers", toggleX + 20, toggleY + 30);
        g.drawString("Images", toggleX + 120, toggleY + 30);
        g.setColor(Color.GREEN);
        if (showNumbers) {
            g.fillRect(toggleX, toggleY, w/2, h);
        } else {
            g.fillRect(toggleX + w/2, toggleY, w/2, h);
        }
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
        if (map.isWon()) {
            System.out.print("you won!");
            status = WON;
        }
    }
    @Override
    public void mouseClicked(MouseEvent e) { //note: 20 x gap, 10 y gap
        if (status == PLAYING) {
            int startX = 75;
            int startY = 200;
            int tileW = 200;
            int tileH = 170;
            int gapX = 20;
            int gapY = 10;
            int cellW = tileW + gapX;
            int cellH = tileH + gapY;
            int c = (e.getX() - startX) / cellW;
            int r = (e.getY() - startY) / cellH;
            int xOffset = (e.getX() - startX) % cellW;
            int yOffset = (e.getY() - startY) % cellH;
            if (xOffset > tileW || yOffset > tileH) {
                return;
            }
            if (r >= 0 && r < layout.length && c >= 0 && c < layout[0].length) {
                boolean moved = map.moveThings(r, c);
                if (moved) {
                    counter++;
                }

            }
            repaint();
        }
        if ((e.getX() > 10 && e.getX() < 160) && (e.getY() > 10 && e.getY() < 110)){ //new game
            reset();
        }
        int toggleX = 300;
        int toggleY = 50;
        int w = 200;
        int h = 50;

        if (e.getX() >= toggleX && e.getX() <= toggleX + w && e.getY() >= toggleY && e.getY() <= toggleY + h) {
            showNumbers = !showNumbers;
            repaint();
            return;
        }
        /*int x = e.getX();
        int y = e.getY();
        int r = -1;
        int c = -1;
        if ((x > 75 && x < 275) && (y > 200 && y < 370)){ //r0 c0
            r = 0;
            c = 0;
            map.moveThings(r,c);
        } else if ((x > 295 && x < 495) && (y > 200 && y < 370)){ //r0 c1
            r = 0;
            c = 1;
            map.moveThings(r,c);
        } else if ((x > 315 && x < 515) && (y > 200 && y < 370)){ // r0 c2
            r = 0;
            c = 2;
            map.moveThings(r,c);
        } else if ((x > 535 && x < 735) && (y > 200 && y < 370)){ //r0 c3
            r = 0;
            c = 3;
            map.moveThings(r,c);
        }
        else if ((x > 75 && x < 275) && (y > 380 && y < 550)){ //r1 c0
            r = 1;
            c = 0;
            map.moveThings(r,c);
        } else if ((x > 295 && x < 495) && (y > 380 && y < 550)){ //r1 c1
            r = 1;
            c = 1;
            map.moveThings(r,c);
        } else if ((x > 315 && x < 515) && (y > 380 && y < 550)){ // r1 c2
            r = 1;
            c = 2;
            map.moveThings(r,c);
        } else if ((x > 535 && x < 735) && (y > 380 && y < 550)){ //r1 c3
            r = 1;
            c = 3;
            map.moveThings(r,c);
        }
        else if ((x > 75 && x < 275) && (y > 560 && y < 730)){ //r2 c0
            r = 2;
            c = 0;
            map.moveThings(r,c);
        } else if ((x > 295 && x < 495) && (y > 560 && y < 730)){ //r2 c1
            r = 2;
            c = 1;
            map.moveThings(r,c);
        } else if ((x > 315 && x < 515) && (y > 560 && y < 730)){ // r2 c2
            r = 2;
            c = 2;
            map.moveThings(r,c);
        } else if ((x > 535 && x < 735) && (y > 560 && y < 730)){ //r2 c3
            r = 2;
            c = 3;
            map.moveThings(r,c);
        }
        else if ((x > 75 && x < 275) && (y > 740 && y < 910)){ //r3 c0
            r = 3;
            c = 0;
            map.moveThings(r,c);
        } else if ((x > 295 && x < 495) && (y > 740 && y < 910)){ //r3 c1
            r = 3;
            c = 1;
            map.moveThings(r,c);
        } else if ((x > 315 && x < 515) && (y > 740 && y < 910)){ // r3 c2
            r = 3;
            c = 2;
            map.moveThings(r,c);
        } else if ((x > 535 && x < 735) && (y > 740 && y < 910)){ //r3 c3
            r = 3;
            c = 3;
            map.moveThings(r,c);
        }else{
            counter--;
        }
        counter++;
        repaint();*/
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

package wumbusWrld;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WumpusPanel extends JPanel implements KeyListener {
    public static final int PLAYING = 0;
    public static final int DEAD = 1;
    public static final int WON = 2;
    private int status;
    private WumpusPlayer  player;
    private BufferedImage floor;
    {
        try {
            floor = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\Floor.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage arrow;
    {
        try {
            arrow = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\arrow.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage fog;
    {
        try {
            fog = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\black.GIF"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage gold;
    {
        try {
            gold = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\gold.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage ladder;
    {
        try {
            ladder = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\ladder.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage pit;
    {
        try {
            pit = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\pit.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage breeze;
    {
        try {
            breeze = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\breeze.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage wumpus;
    {
        try {
            wumpus = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\wumpus.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage deadWumpus;
    {
        try {
            deadWumpus = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\deadwumpus.GIF"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage stench;
    {
        try {
            stench = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\stench.gif"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage playerUp;
    {
        try {
            playerUp = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\playerUp.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage playerDown;
    {
        try {
            playerDown = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\playerDown.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage playerLeft;
    {
        try {
            playerLeft = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\playerLeft.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private BufferedImage playerRight;
    {
        try {
            playerRight = ImageIO.read(new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS10\\rsrc\\playerRight.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public WumpusPanel(){
        JPanel panel = new JPanel();
        panel.setSize(500,500); //50x50 blauwcks
        paint(panel.getGraphics());


    }
    public void paint(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(0,0,getWidth(),getHeight());
        WumpusMap map = new WumpusMap();
        WumpusSquare[][] grid = map.getGrid();
        int x = 0;
        int y = 0;
        for (int r = 0;  r < grid.length; r++){
            for (int c = 0; c < grid[0].length; c++){
                g.drawImage(floor, x, y, null);
            }
            x = 0;
            y += 50;
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}

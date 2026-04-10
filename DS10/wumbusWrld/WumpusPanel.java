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
    private WumpusMap map;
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

        reset();
        repaint();


    }
    public void paint(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(0,0,getWidth(),getHeight());
        WumpusSquare[][] grid = map.getGrid();
        int x = 0;
        int y = 0;
        for (int r = 0;  r < grid.length; r++){ //puts floors everywhere
            for (int c = 0; c < grid[0].length; c++){
                g.drawImage(floor, x, y, null);
                x += 50;
            }
            x = 0;
            y += 50;
        }
        x = 0;
        y = 0;
        for (int r = 0;  r < grid.length; r++){ //writes everything else
            for (int c = 0; c < grid[0].length; c++){
                if (grid[r][c].getWumpus()){
                    g.drawImage(wumpus,x,y,null);
                }
                if (grid[r][c].getPit()){
                    g.drawImage(pit,x,y,null);
                }
                if(grid[r][c].getLadder()){
                    g.drawImage(ladder,x,y,null);
                }
                if (grid[r][c].getGold()){
                    g.drawImage(gold,x,y,null);
                }
                if (grid[r][c].getBreeze()){
                    if (!grid[r][c].getLadder() && !grid[r][c].getPit()) {
                        g.drawImage(breeze, x, y, null);
                    }
                }
                if (grid[r][c].getStench()){
                    if (!grid[r][c].getLadder() && !grid[r][c].getPit()) {
                        g.drawImage(stench, x, y, null);
                    }
                }
                if (r == player.getRowPosition() && c == player.getColPosition()){
                    if (player.getDirection() == 0){ //NORTH
                        g.drawImage(playerUp,x,y,null);
                    }
                    else if (player.getDirection() == 1){ //EAST
                        g.drawImage(playerRight,x,y,null);
                    }
                    else if (player.getDirection() == 2){ //SOUTH
                        g.drawImage(playerDown,x,y,null);
                    }
                    else if (player.getDirection() == 3){ //WEST
                        g.drawImage(playerLeft,x,y,null);
                    }
                }

                x += 50;
            }
            x = 0;
            y += 50;
        }
        this.setVisible(true);
    }
    public void reset(){
        status = PLAYING;
        map = new WumpusMap();
        player = new WumpusPlayer();
        player.setColPosition(map.getLadderCol());
        player.setRowPosition(map.getLadderRow());
    }
    @Override
    public void keyTyped(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W){
            player.setRowPosition(player.getRowPosition()-1);
            repaint();
            System.out.print("yo");
        }
        /*
‘w’
Moves the player up one square
‘s’
Moves the player down one square
‘a’
Moves the player left one square
‘d’
Moves the player right one square
‘i’
Shoots upward
(only works if you have an arrow)
‘k’
Shoots downward
(only works if you have an arrow)
‘j’
Shoots left
(only works if you have an arrow)
‘l’
Shoots right
(only works if you have an arrow)
‘c’
Climbs the ladder
(only works if you have the gold)
‘p’
Picks up the gold
(only when on the square with the gold)
‘n’
Creates a new game
(only works after you win or die)
“*”
Toggles on/off cheat mode
(When on there will be no fog of war)
       */

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}

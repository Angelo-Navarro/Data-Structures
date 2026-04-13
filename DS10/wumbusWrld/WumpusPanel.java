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
    private int toggle = 0;
    private JTextArea messageArea = new JTextArea();
    private JTextArea inventoryArea = new JTextArea();
    private boolean deadWump = false;
    private boolean hasGold = false;
    private boolean hasArrow = true;
    private boolean cheatOn = false;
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
        //JPanel panel = new JPanel();
       // panel.setSize(500,500); //50x50 blauwcks
        setFocusable(true);
        addKeyListener(this);
        reset();
        requestFocusInWindow();
        repaint();


    }
    public void paint(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(0,0,getWidth(),getHeight());
        WumpusSquare[][] grid = map.getGrid();
        //g.drawImage(gold,550,0,null);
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
                if (grid[r][c].getDeadWumpus()){
                    g.drawImage(deadWumpus,x,y,null);
                }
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
                    if (!grid[r][c].getPit()) {
                        g.drawImage(breeze, x, y, null);
                    }
                    if (grid[r][c].getPit()){
                        grid[r][c].setBreeze(false);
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
                boolean visited = map.getGrid()[r][c].getVisited();

                if (!visited && !map.getGrid()[r][c].getLadder()) {
                    if (!cheatOn) {
                        g.drawImage(fog, x, y, null);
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
        deadWump = false;
        hasArrow = true;
        hasGold = false;
        messageArea.setText("");
        updateInventory();

    }
    public JPanel notifPanel(){
        JPanel notifPanel = new JPanel();
        notifPanel.setLayout(null);
        notifPanel.setBounds(0,510,500,290);
        notifPanel.setBackground(Color.BLACK);

        JLabel lbl_inventory = new JLabel("Inventory:");
        lbl_inventory.setForeground(Color.RED); // text color
        lbl_inventory.setBounds(0,0,200,50);
        notifPanel.add(lbl_inventory);

        JLabel lbl_messages = new JLabel("Messages:");
        lbl_messages.setForeground(Color.RED); // text color
        lbl_messages.setBounds(0,50,200,100);
        notifPanel.add(lbl_messages);

        messageArea.setBounds(0,120,300,200);
        messageArea.setForeground(Color.BLUE);
        messageArea.setBackground(Color.BLACK);
        messageArea.setEditable(false);
        notifPanel.add(messageArea);

        inventoryArea.setBounds(0,30,300,50);
        inventoryArea.setForeground(Color.BLUE);
        inventoryArea.setBackground(Color.BLACK);
        inventoryArea.setEditable(false);
        notifPanel.add(inventoryArea);
        updateInventory();
        updateMessages();



        return notifPanel;
    }
    public void updateMessages() {
        messageArea.setText(""); // clear old messages

        int r = player.getRowPosition();
        int c = player.getColPosition();

        WumpusSquare square = map.getGrid()[r][c];

        if (square.getBreeze()) {
            messageArea.append("You feel a breeze\n");
        }
        if (square.getStench() || square.getDeadWumpus()) {
            messageArea.append("You smell a stench\n");
        }
        if (square.getGold()) {
            messageArea.append("You see a glimmer, P to pick up\n");
        }
        if (square.getLadder()) {
            messageArea.append("You bump into a ladder\n");
        }
        if (square.getPit()) {
            messageArea.append("You fell down a pit to your death, N to restart\n");
            status = DEAD;
        }
        if (square.getWumpus()) {
            messageArea.append("You are eaten by the Wumpus, N to restart\n");
            status = DEAD;
        }
        if (deadWump){
            messageArea.append("You hear a scream\n");
            deadWump = false;
        }
        if (status == WON){
            messageArea.append("You Won! Press N to restart :-)\n");
        }
        messageArea.setCaretPosition(messageArea.getDocument().getLength());
        messageArea.revalidate();
        messageArea.repaint();
    }
    public void updateInventory(){
        inventoryArea.setText(""); // clear old messages
        //ImageIcon arrow = new ImageIcon((Image)this.arrow);
        //JLabel lbl_arrow = new JLabel(arrow);
        //lbl_arrow.setBounds(0,50,50,50);
        //ImageIcon gold = new ImageIcon((Image)this.gold);
        //JLabel lbl_gold = new JLabel(gold);
       // lbl_gold.setBounds(0,100,50,50);
        if (hasArrow){
            inventoryArea.append("-Arrow\n");
            //notifPanel().add(lbl_arrow);
        }
        if (hasGold){
            inventoryArea.append("-Gold\n");
            //notifPanel().add(lbl_gold);
        }

    }
    @Override
    public void keyTyped(KeyEvent e) {
        char key = Character.toLowerCase(e.getKeyChar()); // handles uppercase input
        if (status == PLAYING) {
            if (key == 'w' && player.getRowPosition() - 1 > -1) {
                player.setRowPosition(player.getRowPosition() - 1);
                player.setDirection(0);
                map.getGrid()[player.getRowPosition()][player.getColPosition()].setVisited(true);
                updateMessages();
            } else if (key == 's' && player.getRowPosition() + 1 < map.getGrid().length) {
                player.setRowPosition(player.getRowPosition() + 1);
                player.setDirection(2);
                map.getGrid()[player.getRowPosition()][player.getColPosition()].setVisited(true);
                updateMessages();
            } else if (key == 'a' && player.getColPosition() - 1 > -1) {
                player.setColPosition(player.getColPosition() - 1);
                player.setDirection(3);
                map.getGrid()[player.getRowPosition()][player.getColPosition()].setVisited(true);
                updateMessages();
            } else if (key == 'd' && player.getColPosition() + 1 < map.getGrid()[0].length) {
                player.setColPosition(player.getColPosition() + 1);
                player.setDirection(1);
                map.getGrid()[player.getRowPosition()][player.getColPosition()].setVisited(true);
                updateMessages();
            } else if (key == 'i') {
                System.out.println("shoot up");
                player.setDirection(0);
                if (map.getWumpusR() < player.getRowPosition() && map.getWumpusC() == player.getColPosition() && hasArrow){
                    deadWump = true;
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setWumpus(false);
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setDeadWumpus(true);
                }
                hasArrow = false;
                updateMessages();
                updateInventory();
            } else if (key == 'k') {
                System.out.println("shoot down");
                player.setDirection(2);
                if (map.getWumpusR() > player.getRowPosition() && map.getWumpusC() == player.getColPosition() && hasArrow){
                    deadWump = true;
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setWumpus(false);
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setDeadWumpus(true);
                }
                hasArrow = false;
                updateMessages();
                updateInventory();
            } else if (key == 'j') {
                System.out.println("shoot left");
                player.setDirection(3);
                if (map.getWumpusC() < player.getColPosition() && map.getWumpusR() == player.getRowPosition() && hasArrow){
                    deadWump = true;
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setWumpus(false);
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setDeadWumpus(true);
                }
                hasArrow = false;
                updateMessages();
                updateInventory();
            } else if (key == 'l') {
                System.out.println("shoot right");
                player.setDirection(1);
                if (map.getWumpusC() > player.getColPosition() && map.getWumpusR() == player.getRowPosition() && hasArrow){
                    deadWump = true;
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setWumpus(false);
                    map.getGrid()[map.getWumpusR()][map.getWumpusC()].setDeadWumpus(true);
                }
                hasArrow = false;
                updateMessages();
                updateInventory();
            } else if (key == 'p') {
                System.out.println("pick up gold");
                if (map.getGrid()[player.getRowPosition()][player.getColPosition()].getGold()){
                    map.getGrid()[player.getRowPosition()][player.getColPosition()].setGold(false);
                    hasGold = true;
                    updateInventory();
                    repaint();
                }
            } else if (key == 'c') {
                System.out.println("climb ladder");
                if (hasGold && map.getGrid()[player.getRowPosition()][player.getColPosition()].getLadder()){
                    status = WON;
                    updateMessages();
                }
            }
        }
        if (key == 'n' && (status == WON || status == DEAD)) {
            reset();
        }
        else if (key == '*') {
            cheatOn = !cheatOn;
            repaint();
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}

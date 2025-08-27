package entity;

import main.gamePanel;
import main.keyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Player extends entity{
    gamePanel gp;
    keyHandler keyH;
    public Player (gamePanel gp, keyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues(){
        x = 100;
        y = 100;
        speed = 4;
        direction = "up";
    }
    public void getPlayerImage(){
        try{
            up1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerUP-1.png")));
            up2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerUP-2.png")));
            down1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerDOWN-1.png")));
            down2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerDOWN-2.png")));
            right1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerRIGHT-1.png")));
            right2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerRIGHT-2.png")));
            left1 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerLEFT-1.png")));
            left2 = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/playerLEFT-2.png")));

        /*
            up1 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyGYART-1.png"));
            up2 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyGYART-2.png"));
            down1 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyDOWN-1.png"));
            down2 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyDOWN-2.png"));
            right1 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyRIGHT-1.png"));
            right2 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyRIGHT-2.png"));
            left1 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyLEFT-1.png"));
            left2 = ImageIO.read(getClass().getClassLoader().getResourceAsStream("baby/babyLEFT-2.png"));
*/


        }catch (IOException e){
            e.printStackTrace();
        }
    }
    public void update(){
        if (keyH.up == true){
            direction = "up";
            y -= speed;
        }
        else if (keyH.down == true){
            direction = "down";
            y += speed;
        }
        else if (keyH.left == true){
            direction = "left";
            x -= speed;
        }
        else if (keyH.right == true){
            direction = "right";
            x += speed;
        }
        spriteCounter++;
        if (spriteCounter > 10){ //player imagfe changes every 10 frames
            if (spriteNum == 1){
                spriteNum = 2;
            }
            else if (spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }
    public void draw(Graphics2D g2){
        //g2.setColor (Color.WHITE);
        //g2.fillRect (x,y,gp.tileSize,gp.tileSize);
        BufferedImage image = null;
        switch (direction){
            case "up":
                if (spriteNum == 1){
                    image = up1;
                }
                if (spriteNum == 2){
                    image = up2;
                }
                break;
            case "down":
                if (spriteNum == 1){
                    image = down1;
                }
                if (spriteNum == 2){
                    image = down2;
                }
                break;
            case "left":
                if (spriteNum == 1){
                    image = left1;
                }
                if (spriteNum == 2){
                    image = left2;
                }
                break;
            case "right":
                if (spriteNum == 1){
                    image = right1;
                }
                if (spriteNum == 2){
                    image = right2;
                }
                break;
        }
        //extra thing that inserts bounds and makes it so it goes to the other side of bounds

        if (x < 0 || x > 768){
            if (x < 0)
                x = 768;
            else if (x > 768)
                x = 0;
        }
        if (y < 0 || y > 576){
            if (y < 0)
                y = 576;
            else if (y > 576){
                y = 0;
            }
        }


        g2.drawImage (image, x, y, gp.tileSize, gp.tileSize, null);
    }
}

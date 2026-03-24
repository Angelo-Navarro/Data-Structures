package Restaurant;

import javax.swing.*;
import java.awt.*;

public class restFrame extends JFrame {
    Font Dialog = new Font("Dialog", Font.PLAIN, 14);
    Font dialogInput = new Font("DialogInput", Font.PLAIN, 12);
    Font monoSpaced = new Font("Monospaced", Font.BOLD, 10);
    Font serif = new Font("Serif", Font.ITALIC, 18);
    Font sansSerif = new Font("SansSerif", Font.BOLD, 18);

    //colors: blue, orange, green, gray
    //SPIFFOS!! Menu Items

    //spiff-Os
    //spiffo wings
    //spiffos tail


    public restFrame(){
        super("Restaurant");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }
}

package Restaurant;

import javax.swing.*;
import java.text.DecimalFormat;

public class RestaurantFood {
    private String name;
    private String description;
    private double price;
    String imagePath;
    public RestaurantFood(String name, String description, double price, String imagePath){
        this.name = name;
        this.description = description;
        this.price = price;
        this.imagePath = imagePath;
    }
    public JPanel RestaurantPanel(){
        JPanel item = new JPanel();
        item.setLayout(null);
        item.setBounds(35,100,700,250);
        JTextArea descriptionText = new JTextArea();
        descriptionText.setText(description);
        descriptionText.setBounds(100,75,300,100);
        item.add(descriptionText);
        DecimalFormat df = new DecimalFormat("#.##");
        String stringPrice = df.format(price);
        JLabel price = new JLabel( "$" + stringPrice);
        price.setBounds(150,10,500,50);
        item.add(price);
        JLabel names = new JLabel(this.name);
        names.setBounds(50,10,500,50);
        item.add(names);
        ImageIcon icon = new ImageIcon(imagePath);
        JLabel image = new JLabel(icon);
        image.setBounds(200,10,500,500);
        item.add(image);
        return item;
    }
}

package Restaurant;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class RestaurantFood {
    private String name;
    private String description;
    private double price;
    private int quantity = 0;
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
        descriptionText.setLineWrap(true);
        descriptionText.setBounds(100,75,300,100);
        item.add(descriptionText);
        DecimalFormat df = new DecimalFormat("#.##");
        String stringPrice = df.format(price);
        JLabel price = new JLabel( "$" + stringPrice);
        price.setBounds(300,10,500,50);
        item.add(price);
        JLabel names = new JLabel(this.name);
        names.setBounds(50,10,500,50);
        item.add(names);
        ImageIcon icon = new ImageIcon(imagePath);
        Image rescale = icon.getImage();
        Image rerescale = rescale.getScaledInstance(200,200, Image.SCALE_SMOOTH);
        icon = new ImageIcon(rerescale);
        JLabel image = new JLabel(icon);
        image.setBounds(420,10,200,200);
        item.add(image);
        JLabel qtyLabel = new JLabel(String.valueOf(quantity));
        qtyLabel.setHorizontalAlignment(JLabel.CENTER);
        qtyLabel.setBounds(200, 180, 50, 30);
        item.add(qtyLabel);
        JButton plusBtn = new JButton("+");
        plusBtn.setBounds(250, 180, 50, 30);
        item.add(plusBtn);
        JButton minusBtn = new JButton("-");
        minusBtn.setBounds(150, 180, 50, 30);
        item.add(minusBtn);
        minusBtn.setEnabled(false);
        plusBtn.addActionListener(e -> {
            minusBtn.setEnabled(true);
            quantity++;
            qtyLabel.setText(String.valueOf(quantity));
            zeroCheck(minusBtn);
        });
        minusBtn.addActionListener(e -> {
            if(quantity == 0){
                minusBtn.setEnabled(false);
            }
            else if (quantity > 0) {
                minusBtn.setEnabled(true);
                quantity--;
                qtyLabel.setText(String.valueOf(quantity));
                zeroCheck(minusBtn);
            }
        });
        return item;
    }
    public void zeroCheck(JButton minusBtn){
        if (quantity == 0){
            minusBtn.setEnabled(false);
        }
    }
    public int getQuantity() {
        return quantity;
    }
    public double getTotalPrice(){
        return quantity*price;
    }
    public Object getName() {
        return name;
    }
}

package ContactList;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;

public class ContactFrame extends JFrame {
    private JLabel lbl_contacts = new JLabel ("Contacts:");

    private JLabel lbl_firstName = new JLabel ("First Name:");
    private JTextField txt_firstName = new JTextField();

    private JLabel lbl_lastName = new JLabel("Last Name:");
    private JTextField txt_lastName = new JTextField();

    private JButton btn_save = new JButton("Save");
    private JButton btn_delete = new JButton("Delete");
    private JButton btn_clearSelection = new JButton("Clear");

    private ArrayList<Person> contacts = new ArrayList<>();

    public ContactFrame(){
        super("Contact List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setSize(400,400);

        lbl_contacts.setBounds(20,20,100,20);
        add(lbl_contacts);
        

    }
}

package ContactList;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;


public class ContactFrame extends JFrame {
    private JLabel lbl_contacts = new JLabel ("Contacts:");

    private JList<Person> list_contacts = new JList<>();
    private JScrollPane scr_contacts;


    private JLabel lbl_firstName = new JLabel ("First Name:");
    private JTextField txt_firstName = new JTextField();

    private JLabel lbl_lastName = new JLabel("Last Name:");
    private JTextField txt_lastName = new JTextField();

    private JLabel lbl_phoneNum = new JLabel("Phone #:");
    private JTextField txt_phoneNum = new JTextField();

    private JLabel lbl_address = new JLabel("Address");
    private JTextField txt_address = new JTextField();

    private JButton saveChanges = new JButton("Save Changes");
    private JButton newButton = new JButton("New");

    private JButton btn_save = new JButton("Save");
    private JButton btn_delete = new JButton("Delete");
    private JButton btn_clearSelection = new JButton("Clear");

    private ArrayList<Person> contacts = new ArrayList<>();

    public ContactFrame(){
        super("Contact List");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dataSave();
            }
        });
        setLayout(null);
        setSize(400,400);

        lbl_contacts.setBounds(20,20,100,20);
        add(lbl_contacts);

        scr_contacts = new JScrollPane(list_contacts);
        scr_contacts.setBounds(20,40,120,200);
        scr_contacts.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scr_contacts);

        list_contacts.addListSelectionListener(e -> selectionChange());

        btn_clearSelection.setBounds(40,250,80,30);
        btn_clearSelection.addActionListener(e -> clearSelection());
        btn_clearSelection.setEnabled(false);
        add(btn_clearSelection);

        lbl_firstName.setBounds(170,25,100,20);
        add(lbl_firstName);
        txt_firstName.setBounds(170,45,180,20);
        add(txt_firstName);

        lbl_lastName.setBounds(170,65,100,20);
        add(lbl_lastName);
        txt_lastName.setBounds(170,85,180,20);
        add(txt_lastName);

        lbl_phoneNum.setBounds(170,105,100,20);
        add(lbl_phoneNum);
        txt_phoneNum.setBounds(170,125,180,20);
        add(txt_phoneNum);

        lbl_address.setBounds(170,145,100,20);
        add(lbl_address);
        txt_address.setBounds(170,165,180,20);
        add(txt_address);

        saveChanges.setBounds(170,210,150,30);
        saveChanges.setVisible(false);
        saveChanges.setEnabled(false);
        add(saveChanges);
        saveChanges.addActionListener(e->save());
        btn_save.setBounds(170,250,80,30);
        btn_save.addActionListener(e -> save());
        add (btn_save);
        newButton.setBounds(270,250,80,30);
        add(newButton);
        newButton.addActionListener(e -> newPress());
        btn_delete.setBounds(170,250,150,30);
        btn_delete.addActionListener(e -> delete());
        btn_delete.setEnabled(false);
        btn_delete.setVisible(false);
        add (btn_delete);
        loadData();
        setVisible(true);
    }
    public void loadData(){
        try (BufferedReader reader = new BufferedReader(new FileReader("contacts.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1); // keep empty values

                Person p = new Person(parts[0], parts[1]);

                if (!parts[2].isEmpty()) {
                    p.setPhoneNum(parts[2]);
                }

                if (!parts[3].isEmpty()) {
                    p.setAddress(parts[3]);
                }

                contacts.add(p);
            }

            list_contacts.setListData(contacts.toArray(new Person[0]));

        } catch (Exception e) {
            // File won't exist first time — that's fine
        }
    }
    public void dataSave(){
        try (PrintWriter out = new PrintWriter(new FileWriter("contacts.txt"))) {
            for (Person p : contacts) {
                out.println(p.getFirstName() + "," + p.getLastName() + "," + (p.getPhoneNum() == null ? "" : p.getPhoneNum()) + "," + (p.getAddress() == null ? "" : p.getAddress()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        dispose();
        System.exit(0);
        dispose();
        System.exit(0);
    }
    public void selectionChange(){
        if (list_contacts.getSelectedIndex() == -1){
            btn_clearSelection.setEnabled(false);
            saveChanges.setEnabled(false);
            saveChanges.setVisible(false);
            btn_delete.setEnabled(false);
            btn_delete.setVisible(false);
            btn_save.setVisible(true);
            btn_save.setEnabled(true);
            newButton.setVisible(true);
            newButton.setEnabled(true);
            txt_firstName.setText("");
            txt_lastName.setText("");
        }else{
            btn_clearSelection.setEnabled(true);
            btn_delete.setEnabled(true);
            saveChanges.setEnabled(true);
            btn_delete.setVisible(true);
            saveChanges.setVisible(true);
            btn_save.setVisible(false);
            btn_save.setEnabled(false);
            newButton.setVisible(false);
            newButton.setEnabled(false);
            txt_firstName.setText(list_contacts.getSelectedValue().getFirstName());
            txt_lastName.setText(list_contacts.getSelectedValue().getLastName());
            txt_address.setText(list_contacts.getSelectedValue().getAddress());
            txt_phoneNum.setText(list_contacts.getSelectedValue().getPhoneNum());
        }
    }
    public void clearSelection(){
        list_contacts.clearSelection();
        txt_firstName.setText("");
        txt_lastName.setText("");
        txt_phoneNum.setText("");
        txt_address.setText("");
    }
    public void save(){
        if (txt_firstName.getText().isEmpty() || txt_lastName.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"first and last name is needed lol");
            return;
        }
        if (list_contacts.getSelectedIndex() == -1){
            Person person = new Person (txt_firstName.getText(), txt_lastName.getText());
            if (!txt_address.getText().isEmpty()){
                person.setAddress(txt_address.getText());
            }
            if(!txt_phoneNum.getText().isEmpty()){
                char[] chars = txt_phoneNum.getText().toCharArray();
                for (char c : chars){
                    if (!"1234567890-".contains(c + "")){
                        txt_phoneNum.setText("");
                        break;
                    }
                }
                person.setPhoneNum(txt_phoneNum.getText());
            }
            contacts.add(person);
            Collections.sort(contacts);
            list_contacts.setListData(contacts.toArray(new Person[0]));
        }
        else{
            Person person = list_contacts.getSelectedValue();
            person.setFirstName(txt_firstName.getText());
            person.setLastName(txt_lastName.getText());
            if (!txt_address.getText().isEmpty()){
                person.setAddress(txt_address.getText());
            }
            if(!txt_phoneNum.getText().isEmpty()){
                char[] chars = txt_phoneNum.getText().toCharArray();
                for (char c : chars){
                    if (!"1234567890-".contains(c + "")){
                        txt_phoneNum.setText("");
                        break;
                    }
                }
                person.setPhoneNum(txt_phoneNum.getText());
            }
            list_contacts.setListData(contacts.toArray(new Person[0]));
        }
        txt_firstName.setText("");
        txt_lastName.setText("");
        txt_phoneNum.setText("");
        txt_address.setText("");
    }
    public void delete(){
        contacts.remove(list_contacts.getSelectedIndex());
        Collections.sort(contacts);
        list_contacts.setListData(contacts.toArray(new Person[0]));
        txt_firstName.setText("");
        txt_lastName.setText("");
        txt_phoneNum.setText("");
        txt_address.setText("");
    }
    public void newPress(){
        System.out.print("hi");
        contacts.clear();
        list_contacts.setListData(contacts.toArray(new Person[0]));
        txt_firstName.setText("");
        txt_lastName.setText("");
        txt_phoneNum.setText("");
        txt_address.setText("");
    }}

package textEditor;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.PrintWriter;

public class textFrame extends JFrame {
    private JTabbedPane tabbedPane;
    JMenuBar menuBar = new JMenuBar();

    JMenu fileMenu = new JMenu("File");
    JMenu editMenu = new JMenu("Edit");

    JMenuItem createItem = new JMenuItem("Create");
    JMenuItem openItem = new JMenuItem("Open");
    JMenuItem saveItem = new JMenuItem("Save");
    JMenuItem saveAsItem = new JMenuItem("Save As");
    JMenuItem exitItem = new JMenuItem("Exit");

    JMenuItem fontItem = new JMenuItem("Font");
    JMenuItem replaceItem = new JMenuItem("Replace");
    JMenuItem wordCountItem = new JMenuItem("Word Count");

    public textFrame(){
        super("Text Editor");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        tabbedPane = new JTabbedPane();
        add(tabbedPane);
        createMenus();
        setVisible(true);
    }
    private void createMenus(){
        fileMenu.add(createItem);
        fileMenu.add(openItem);
        saveItem.setEnabled(false);
        fileMenu.add(saveItem);
        saveAsItem.setEnabled(false);
        fileMenu.add(saveAsItem);
        fileMenu.add(exitItem);

        fontItem.setEnabled(false);
        editMenu.add(fontItem);
        replaceItem.setEnabled(false);
        editMenu.add(replaceItem);
        wordCountItem.setEnabled(false);
        editMenu.add(wordCountItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        createItem.addActionListener(e -> createTab(""));
        //createItem.addActionListener(e -> createTab("Unnamed" + (tabbedPane.getTabCount()+1)));
        wordCountItem.addActionListener(e -> {
            JTextArea area = getCurrentTextArea();
            String text = area.getText().trim();
            if(text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Word Count: 0");
                return;
            }
            String[] words = text.split("\\s+");
            JOptionPane.showMessageDialog(this, "Word Count: " + words.length);
        });
        exitItem.addActionListener(e -> exitCheck());
        replaceItem.addActionListener(e -> replace());
        fontItem.addActionListener(e -> fontFrame());
        openItem.addActionListener(e -> {
            try {
                fileManagement(1);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }); //new
        saveItem.addActionListener(e -> {
            try {
                fileManagement(2);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }); //new
        saveAsItem.addActionListener(e -> {
            try {
                fileManagement(3);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }); // new
        setJMenuBar(menuBar);
    }
    private void exitCheck(){
        for(int x =0; x < tabbedPane.getTabCount(); x++){
            if (tabbedPane.getTitleAt(x).endsWith("*")) {
                int response = JOptionPane.showConfirmDialog(this, "Unsaved data will be lost. Exit anyway?", "Warning", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    dispose();
                } else {
                    return;
                }
                break;
            }
        }
        dispose();
    }
    private void fileManagement(int choice) throws IOException { //new
        if (choice == 1) { //open
            JFileChooser openPicker = new JFileChooser("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\Saves");
            FileNameExtensionFilter fnef = new FileNameExtensionFilter("Text Filter", "txt", "text");
            openPicker.setFileFilter(fnef);
            int result = openPicker.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = openPicker.getSelectedFile();
                createTab(selectedFile.getName());
                Scanner fileScan = new Scanner(selectedFile);
                String s = "";
                String fontName = fileScan.nextLine();
                String fontSize = fileScan.nextLine();
                while (fileScan.hasNextLine()){
                    s += fileScan.nextLine() + "\n";
                }
                getCurrentTextArea().setText(s);
                int index =-1;
                if (fontName.equals("Dialog")){
                    index = 0;
                } if (fontName.equals("DialogInput")){
                    index = 1;
                } if (fontName.equals( "Monospaced")){
                    index = 2;
                } if (fontName.equals("Serif")){
                    index = 3;
                } if (fontName.equals("SansSerif")){
                    index = 4;
                }
                ArrayList<Font> fonts = new ArrayList<>();
                String[] hello = {"Dialog", "DialogInput", "Monospaced", "Serif", "SansSerif"};
                goob = new JComboBox<>(hello);
                Font Dialog = new Font("Dialog", Font.PLAIN, 14);
                fonts.add(Dialog);
                Font dialogInput = new Font("DialogInput", Font.PLAIN, 12);
                fonts.add(dialogInput);
                Font monoSpaced = new Font("Monospaced", Font.BOLD, 10);
                fonts.add(monoSpaced);
                Font serif = new Font("Serif", Font.ITALIC, 18);
                fonts.add(serif);
                Font sansSerif = new Font("SansSerif", Font.BOLD, 18);
                fonts.add(sansSerif);
                if (index != -1) {
                    goob.setSelectedItem(hello[index]);
                }
                if(!fontSize.isBlank()) {
                    txt_fontSize.setText(fontSize);
                }
                System.out.print(goob.getSelectedItem());
                //tabbedPane.setSelectedIndex(tabbedPane.getTabCount());
                fontSave(fonts);
                yayTheresATabNow();
            }
        }
        else if(choice == 2) { //save
            String fileName = tabbedPane.getTitleAt(tabbedPane.getSelectedIndex());
            if (fileName.endsWith("*")) {
                fileName = fileName.substring(0, fileName.length() - 1);
            }
            if (!fileName.endsWith(".txt")) {
                fileName += ".txt";
            }
            String path = "C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\Saves\\";
            //String path = "C:\\Users\\grape\\Documents\\GitHub\\Data-Structures\\DS9\\Saves\\";
            File file = new File(path + fileName);
            if (!file.exists()) {
                file.createNewFile();
            }
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.println(goob.getSelectedItem());
                writer.println(fontSizeSaver);
                writer.print(getCurrentTextArea().getText());
            }
            String title = tabbedPane.getTitleAt(tabbedPane.getSelectedIndex());
            if (title.contains("*")) {
                title = title.substring(0, title.indexOf("*"));
                tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), title);
            }
        }
        else if(choice == 3){ //save as
            JFileChooser savePicker = new JFileChooser("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\Saves");
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Text Files", "txt");
            savePicker.setFileFilter(filter);
            int result = savePicker.showSaveDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = savePicker.getSelectedFile();
                if (!file.getName().endsWith(".txt")) {
                    file = new File(file.getAbsolutePath() + ".txt");
                }
                try (PrintWriter writer = new PrintWriter(file)) {
                    writer.println(goob.getSelectedItem());
                    writer.println(fontSizeSaver);
                    writer.print(getCurrentTextArea().getText());
                }
                tabbedPane.setTitleAt(tabbedPane.getSelectedIndex(), file.getName());
            }
        }
    }
    private JComboBox<String> goob = new JComboBox<>();
    private JLabel lbl_fontSize = new JLabel("Font Size:");
    private JLabel lbl_fontSelection = new JLabel("Pick a Font:");
    private JTextField txt_fontSize = new JTextField();
    private JFrame fontChoices = new JFrame();
    private String fontSizeSaver = "";
    private void fontFrame(){ //work on this
        fontChoices = new JFrame();
        fontChoices.setTitle("Fonts");
        fontChoices.setSize(200,400);
        fontChoices.setLayout(null);
        fontChoices.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ArrayList<Font> fonts = new ArrayList<>();
        String[] hello = {"Dialog", "DialogInput", "Monospaced", "Serif", "SansSerif"};
        goob = new JComboBox<>(hello);
        Font Dialog = new Font("Dialog", Font.PLAIN, 14);
        fonts.add(Dialog);
        Font dialogInput = new Font("DialogInput", Font.PLAIN, 12);
        fonts.add(dialogInput);
        Font monoSpaced = new Font("Monospaced", Font.BOLD, 10);
        fonts.add(monoSpaced);
        Font serif = new Font("Serif", Font.ITALIC, 18);
        fonts.add(serif);
        Font sansSerif = new Font("SansSerif", Font.BOLD, 18);
        fonts.add(sansSerif);
        JButton save = new JButton("save");
        save.addActionListener(e -> fontSave(fonts));
        JButton cancel = new JButton("cancel");
        cancel.addActionListener(e -> fontChoices.dispose());
        goob.setBounds(10,50,100,30);
        fontChoices.add(goob);
        lbl_fontSelection.setBounds(10,10,100,30);
        fontChoices.add(lbl_fontSelection);
        lbl_fontSize.setBounds(10,90,100,30);
        fontChoices.add(lbl_fontSize);
        txt_fontSize.setBounds(10,130,100,30);
        fontChoices.add(txt_fontSize);
        save.setBounds(10,170,100,30);
        fontChoices.add(save);
        cancel.setBounds(10,210,100,30);
        fontChoices.add(cancel);

        fontChoices.setVisible(true);
    }
    private void fontSave(ArrayList<Font> fonts){
        JTextArea area = getCurrentTextArea();
        fontSizeSaver = txt_fontSize.getText();
        Font selectedFont = fonts.get(goob.getSelectedIndex());
        int fontSize = -1;
        if (txt_fontSize.getText().isBlank()){
            fontSize = 12;
        }else {
            fontSize = Integer.parseInt(txt_fontSize.getText());
        }
        selectedFont = new Font(selectedFont.getName(), selectedFont.getStyle(), fontSize); //fix this or jason dies
        area.setFont(selectedFont);
        fontChoices.dispose();
        markUnsaved();
    }
    private void replace(){
        String find = JOptionPane.showInputDialog("Text to replace:");
        String replace = JOptionPane.showInputDialog("Replacement:");
        JTextArea area = getCurrentTextArea();
        String text = area.getText();
        text = text.replace(find, replace);
        area.setText(text);
    }
    private void createTab(String name){
        if (name.isBlank()) { //unnamed
            File fileForCheck = new File("C:\\Users\\K1635784\\OneDrive - Katy Independent School District\\GitHub\\Data-Structures\\DS9\\Saves\\Unnamed" + (tabbedPane.getTabCount() + 1) + ".txt");
            int n = 1;
            if (fileForCheck.exists()) {
                n += Integer.parseInt(fileForCheck.getName().charAt(7) + "");
            }
            name = "Unnamed" + (tabbedPane.getTabCount() + n);
        }
        JTextArea txtArea = new JTextArea();
        txtArea.setLineWrap(true);
        txtArea.setWrapStyleWord(true);
        txtArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                markUnsaved();
            }
            public void removeUpdate(DocumentEvent e) {
                markUnsaved();
            }
            public void changedUpdate(DocumentEvent e) {
                markUnsaved();
            }
        });
        JScrollPane scrPane = new JScrollPane(txtArea);
        scrPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        tabbedPane.addTab(name, scrPane);
        tabbedPane.setSelectedIndex(tabbedPane.getTabCount()-1);
        yayTheresATabNow();
    }
    private JTextArea getCurrentTextArea() {
        JScrollPane scroll = (JScrollPane) tabbedPane.getSelectedComponent();
        return (JTextArea) scroll.getViewport().getView();
    }
    private void markUnsaved() {
        int index = tabbedPane.getSelectedIndex();
        String title = tabbedPane.getTitleAt(index);
        if(!title.endsWith("*")) {
            tabbedPane.setTitleAt(index, title + "*");
        }
    }
    private void yayTheresATabNow(){
        saveItem.setEnabled(true);
        saveAsItem.setEnabled(true);
        fontItem.setEnabled(true);
        replaceItem.setEnabled(true);
        wordCountItem.setEnabled(true);
    }

}

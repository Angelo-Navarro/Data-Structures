package textEditor;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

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
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tabbedPane = new JTabbedPane();
        add(tabbedPane);
        createMenus();
        setVisible(true);
    }
    private void createMenus(){
        fileMenu.add(createItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.add(exitItem);

        editMenu.add(fontItem);
        editMenu.add(replaceItem);
        editMenu.add(wordCountItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        createItem.addActionListener(e -> createTab("Unnamed" + (tabbedPane.getTabCount()+1)));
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
        exitItem.addActionListener(e -> dispose());
        replaceItem.addActionListener(e -> replace());
        fontItem.addActionListener(e -> fontFrame());
        setJMenuBar(menuBar);
    }
    private void fontFrame(){ //work on this
        JComboBox<String> goob = new JComboBox<>();

        JFrame fontChoices = new JFrame();
        fontChoices.setTitle("Fonts");
        fontChoices.setSize(100,100);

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

}

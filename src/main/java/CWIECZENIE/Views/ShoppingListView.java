package CWIECZENIE.Views;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ShoppingListView {
    private JLabel itemLabel;
    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JPanel mainPanel;
    private JList list1itemsList;


    public JFrame generate() {
        final var frame = new JFrame();
        frame.setContentPane(mainPanel);
        frame.setTitle("Dynamiczna Lista Zakupów");
        frame.setBounds(200, 200, 650, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        return frame;
    }

    public int getSelectedListIndex() {
        return list1itemsList.getSelectedIndex();
    }

    public void addAddHandler(ActionListener listener) {
        addButton.addActionListener(listener);
    }

    public void addDeleteHandler(ActionListener listener) {
        deleteButton.addActionListener(listener);
    }

    public String getFieldText() {
        return itemInput.getText();
    }

    public void setFieldText(String text) {
        itemInput.setText(text);
    }

    public void setListModel(DefaultListModel<String> model) {
        list1itemsList.setModel(model);
    }
}

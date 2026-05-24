package ZADANIE.Views;

import ZADANIE.Config.AppConstants;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;

public class AppView extends ViewTemplate {
    private final JFrame frame;

    private JPanel insertPnl;
    private JTextField insertTxf;
    private JButton insertBtn;
    private JPanel mainPnl;
    private JList listLst;
    private JPanel counterPnl;
    private JPanel listPnl;
    private JScrollPane listScp;
    private JLabel counterLbl;
    private JButton deleteBtn;

    public AppView() {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle(AppConstants.APP_NAME);
        frame.setLocation(200, 200);
        frame.setSize(AppConstants.WINDOW_SIZE);
        frame.setContentPane(mainPnl);
    }

    @Override
    public void stylise() {

    }

    public void displayError(String message) {
        JOptionPane.showMessageDialog(mainPnl, message,"Błąd", JOptionPane.ERROR_MESSAGE);
    }

    public void displayInformation(String message) {
        JOptionPane.showMessageDialog(mainPnl, message, "Informacja", JOptionPane.INFORMATION_MESSAGE) ;
    }

    public void setDeleteHandler(ActionListener listener) {
        deleteBtn.addActionListener(listener);
    }
    public void setInsertHandler(ActionListener listener) {
        insertBtn.addActionListener(listener);
    }

    public void setMouseHandler(MouseListener listener) {
        listLst.addMouseListener(listener);
    }

    public void setListModel(ListModel model) {
        listLst.setModel(model);
    }

    public int getSelectedListIndex() {
        return listLst.getSelectedIndex();
    }

    public String getInsertTxt() {
        return insertTxf.getText();
    }

    public void setInsertTxt(String txt) {
        insertTxf.setText(txt);
    }

    public void setCounter(int count) {
        counterLbl.setText(String.valueOf(count));
    }

    public JFrame getFrame() {
        return frame;
    }
}

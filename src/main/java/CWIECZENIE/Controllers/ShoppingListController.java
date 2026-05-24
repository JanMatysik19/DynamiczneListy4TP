package CWIECZENIE.Controllers;

import CWIECZENIE.Views.ShoppingListView;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class ShoppingListController {
    private final DefaultListModel<String> listModel;
    private final ShoppingListView view;

    public ShoppingListController(DefaultListModel<String> listModel, ShoppingListView view) {
        this.listModel = listModel;
        this.view = view;

        view.setListModel(listModel);
        view.addAddHandler(this::handleAddItem);
        view.addDeleteHandler(this::handleDeleteItem);
    }

    public void handleAddItem(ActionEvent e) {
        final var data = view.getFieldText();
        listModel.addElement(data);
        view.setFieldText("");
    }

    public void handleDeleteItem(ActionEvent e) {
        final var index = view.getSelectedListIndex();
        if(index >= 0 && index < listModel.getSize()) listModel.removeElementAt(index);
    }
}

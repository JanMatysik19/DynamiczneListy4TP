package CWIECZENIE;

import CWIECZENIE.Controllers.ShoppingListController;
import CWIECZENIE.Views.ShoppingListView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        final var view = new ShoppingListView();
        final var listModel = new DefaultListModel<String>();
        final var controller = new ShoppingListController(listModel, view);

        final var frame = view.generate();
        frame.setVisible(true);
    }
}

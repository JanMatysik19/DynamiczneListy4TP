package ZADANIE.Controllers;

import ZADANIE.Views.AppView;

import javax.swing.*;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AppController {
    private final DefaultListModel<String> listModel;
    private final AppView appView;

    public AppController(AppView appView, DefaultListModel<String> listModel) {
        this.appView = appView;
        this.listModel = listModel;

        appView.setListModel(listModel);
        listModel.addListDataListener(new ListModelChangeHandler());
        appView.setMouseHandler(new DoubleClickMouseHandler());
        appView.setInsertHandler(this::handleInsert);
        appView.setDeleteHandler(this::handleDelete);
    }

    private void deleteSelectedListElement() {
        final var selectedIndex = appView.getSelectedListIndex();
        if(selectedIndex < 0 || selectedIndex >= listModel.getSize()) {
            appView.displayError("Wymagane jest aby usuwany element był zaznaczony.");
            return;
        }

        final var task = listModel.get(selectedIndex);

        listModel.remove(selectedIndex);
        appView.displayInformation("Zadanie \"%s\" zostało usunięte.".formatted(task));
    }

    private void handleDelete(ActionEvent event) {
        deleteSelectedListElement();
    }

    private void handleInsert(ActionEvent event) {
        final var txt = appView.getInsertTxt().trim();
        if(txt.isBlank()) {
            appView.displayError("Nazwa zadania nie może być pusta.");
            return;
        }

        listModel.addElement(txt);
        appView.setInsertTxt("");
        appView.displayInformation("Zadanie \"%s\" zostało dodane.".formatted(txt));
    }

    private class ListModelChangeHandler implements ListDataListener {
        @Override
        public void contentsChanged(ListDataEvent e) {}

        @Override
        public void intervalAdded(ListDataEvent e) {
            appView.setCounter(listModel.getSize());
        }

        @Override
        public void intervalRemoved(ListDataEvent e) {
            appView.setCounter(listModel.getSize());
        }
    }

    private class DoubleClickMouseHandler extends MouseAdapter {
        public void mouseDoubleClicked(MouseEvent e) {
            deleteSelectedListElement();
        }


        private Point prevClickPoint = null;

        @Override
        public void mouseClicked(MouseEvent e) {
            super.mouseClicked(e);
            final var currClickPoint = e.getPoint();

            if(currClickPoint.equals(prevClickPoint)) {
                prevClickPoint = null;
                mouseDoubleClicked(e);
            } else {
                prevClickPoint = currClickPoint;
            }
        }

        @Override
        public void mouseMoved(MouseEvent e) {
            super.mouseMoved(e);
            prevClickPoint = null;
        }
    }
}

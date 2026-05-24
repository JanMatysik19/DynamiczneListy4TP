package ZADANIE;

import ZADANIE.Controllers.AppController;
import ZADANIE.Views.AppView;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        FlatMacLightLaf.setup();

        final var view = new AppView();
        final var model = new DefaultListModel<String>();
        new AppController(view, model);

        SwingUtilities.invokeLater(() -> view.getFrame().setVisible(true));
    }
}

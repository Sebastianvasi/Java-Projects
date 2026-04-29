package org.example;

import javax.swing.SwingUtilities;
import view.ZooView;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ZooView();
        });

    }
}
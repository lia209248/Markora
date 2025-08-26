package Markora.UI;

import Markora.Markora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;

public class MainWindow extends JFrame {

    Markora markora = null;

    public MainWindow(String APPTitle, Markora markora) {
        super(APPTitle);
        setLayout(new BorderLayout());
        setSize(800, 800);
        this.markora = markora;

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                markora.setActiveWindow();
            }
        });
    }

    public Markora getMarkora() {
        return markora;
    }
}

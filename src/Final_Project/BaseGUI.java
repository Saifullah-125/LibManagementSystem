package Final_Project;

import javax.swing.*;
import java.awt.*;

public abstract class BaseGUI extends JFrame {
    public BaseGUI(String title) {
        setTitle(title);
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setFocusable(false);
        // center the window
    }

    // Abstract method that the subclasses will implement
    public abstract void setupUI();
}
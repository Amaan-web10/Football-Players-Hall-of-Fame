package main;

import java.awt.Color;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import ui.DashboardGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                Color bg = new Color(12, 19, 29);
                Color panel = new Color(22, 32, 45);
                Color gold = new Color(238, 211, 148);
                Color text = new Color(238, 240, 243);
                UIManager.put("TabbedPane.background", panel);
                UIManager.put("TabbedPane.foreground", gold);
                UIManager.put("TabbedPane.selected", new Color(49, 57, 66));
                UIManager.put("OptionPane.background", bg);
                UIManager.put("Panel.background", bg);
                UIManager.put("OptionPane.messageForeground", text);
                UIManager.put("Label.foreground", text);
                UIManager.put("TextField.background", panel);
                UIManager.put("TextField.foreground", text);
                UIManager.put("TextField.caretForeground", gold);
                UIManager.put("Button.background", panel);
                UIManager.put("Button.foreground", gold);
                UIManager.put("ComboBox.background", panel);
                UIManager.put("ComboBox.foreground", text);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            new DashboardGUI().setVisible(true);
        });
    }
}

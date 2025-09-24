package org.example.app;

import org.example.app.DAO.DatabaseConnection;
import org.example.app.UI.MusicCollectionApp;
import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        if (!DatabaseConnection.testConnection()) {
            JOptionPane.showMessageDialog(null,
                    "Не удалось подключиться к базе данных!\nПроверьте настройки подключения.",
                    "Ошибка подключения",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            MusicCollectionApp app = new MusicCollectionApp();
            app.setVisible(true);

            app.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    try {
                        DatabaseConnection.closeConnection();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                    System.exit(0);
                }
            });
        });
    }
}
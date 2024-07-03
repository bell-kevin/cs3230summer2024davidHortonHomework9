package com.weber.cs3230.adminapp;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class AlexaAdminApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(AlexaAdminApp::showMainFrame);
    }

    private static void showMainFrame() {
        JFrame mainFrame = new JFrame("Alexa Admin Utility");
        mainFrame.setPreferredSize(new Dimension(500, 500));
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.add(createMainPanel());
        mainFrame.pack();
        mainFrame.setVisible(true);
    }

    private static JComponent createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JLabel("Kevin's Alexa Admin Utility"), BorderLayout.NORTH);
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        return mainPanel;
    }

    private static JComponent createTablePanel() {
        String[] columnNames = {"Intent Name", "Date Added"};
        Object[][] data = {
                {"HowAreYou", "07/02/2024"},
                {"WhatIsYourFavoriteColor", "07/02/2024"},
                {"TellMeAJoke", "07/02/2024"},
                {"WhatsTheWeatherLikeToday", "07/02/2024"},
                {"WhoIsYourCreator", "07/02/2024"},
                {"WhatIsYourName", "07/02/2024"},
                {"CanYouTellMeFact", "07/02/2024"},
                {"WhatIsTheMeaningOfLife", "07/02/2024"},
                {"DoYouSleep", "07/02/2024"},
                {"CanYouEat", "07/02/2024"}
        };
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        return scrollPane;
    }

    private static JComponent createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(new JButton("Add Row"));
        buttonPanel.add(new JButton("Delete Selected Row"));
        buttonPanel.add(new JButton("Edit Selected Row"));
        return buttonPanel;
    }
}


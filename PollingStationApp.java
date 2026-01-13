/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mein2;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author студент
 */
public class PollingStationApp extends JFrame {
    private int countX = 0, countY = 0, countZ = 0;

    private JLabel lblCountX, lblCountY, lblCountZ;

    public PollingStationApp() {
        setTitle("🗳️ Polling Station");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("🗳️ Virtual Polling Station", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setOpaque(true);
        title.setBackground(new Color(34, 167, 240));
        title.setForeground(Color.white);
        title.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));
        add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 30, 30));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        buttonPanel.setBackground(new Color(236, 240, 241));

        buttonPanel.add(createVoteButton("Option X", new Color(85, 239, 196)));
        buttonPanel.add(createVoteButton("Option Y", new Color(253, 67, 67)));
        buttonPanel.add(createVoteButton("Option Z", new Color(255, 204, 0)));

        add(buttonPanel, BorderLayout.CENTER);

        JPanel resultPanel = new JPanel(new GridLayout(1, 3, 30, 30));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(15, 40, 25, 40));
        resultPanel.setBackground(new Color(236, 240, 241));

        lblCountX = createResultLabel("Option X Votes: 0");
        lblCountY = createResultLabel("Option Y Votes: 0");
        lblCountZ = createResultLabel("Option Z Votes: 0");

        resultPanel.add(lblCountX);
        resultPanel.add(lblCountY);
        resultPanel.add(lblCountZ);

        add(resultPanel, BorderLayout.SOUTH);
    }

    private JPanel createVoteButton(String label, Color color) {
        JButton btnVote = new JButton("Vote for " + label);
        btnVote.setFont(new Font("Sans-serif", Font.BOLD, 18));
        btnVote.setBackground(color);
        btnVote.setForeground(Color.white);
        btnVote.setFocusPainted(false);

        btnVote.addActionListener(e -> {
            if (label.contains("X")) countX++;
            else if (label.contains("Y")) countY++;
            else if (label.contains("Z")) countZ++;
            refreshResults();
        });

        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(label, JLabel.CENTER);
        titleLabel.setFont(new Font("Sans-serif", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        panel.setBackground(Color.white);
        panel.setBorder(BorderFactory.createLineBorder(color, 4));
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(btnVote, BorderLayout.CENTER);

        return panel;
    }

    private JLabel createResultLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(new Font("Sans-serif", Font.BOLD, 18));
        label.setOpaque(true);
        label.setBackground(Color.white);
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
        return label;
    }

    private void refreshResults() {
        lblCountX.setText("Option X Votes: " + countX);
        lblCountY.setText("Option Y Votes: " + countY);
        lblCountZ.setText("Option Z Votes: " + countZ);
    }
}

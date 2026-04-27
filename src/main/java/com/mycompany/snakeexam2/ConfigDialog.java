package com.mycompany.snakeexam2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConfigDialog extends JDialog {


    public ConfigDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        Container panel = getContentPane();
        panel.setLayout(new GridLayout(3, 2));
        panel.setPreferredSize(new Dimension(200, 80));

        JLabel labelName = new JLabel("User name:");
        panel.add(labelName, null, 0);
        JTextField textFieldName = new JTextField();
        panel.add(textFieldName);
        JLabel labelLevel = new JLabel("Level:");
        panel.add(labelLevel);
        setModal(true);

        JComboBox comboBox = new JComboBox();
        comboBox.addItem("1");
        comboBox.addItem("2");
        comboBox.addItem("3");
        comboBox.addItem("4");
        panel.add(comboBox);
        JButton buttonOK = new JButton("ok");
        panel.add(buttonOK);
        panel.add(new JPanel());
        pack();
        setLocationRelativeTo(null);
        buttonOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Config.playerName = textFieldName.getText();
                Config.level = comboBox.getSelectedIndex();
                dispose();
            }
        });
    }
}

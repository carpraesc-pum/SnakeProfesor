package com.mycompany.snakeexam2;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private JPanel mainPanel;
    private Board board;
    private ScoreBoard scoreboard;

    public Main(String title) {
        super(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        scoreboard = new ScoreBoard();
        board = new Board(scoreboard);

        Dimension dimension = new Dimension();
        dimension.width = 800;
        dimension.height = 600;
        mainPanel = new JPanel();

        mainPanel.setPreferredSize(dimension);
        mainPanel.setLayout(new BorderLayout());

        mainPanel.add(board, BorderLayout.CENTER);
        mainPanel.add(scoreboard, BorderLayout.PAGE_END);

        setContentPane(mainPanel);
        createMenu();
        pack();
        setLocationRelativeTo(null);

        //board.initGame();
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new Main("Snake game");
                frame.setVisible(true);
            }
        });
    }

    private void createMenu() {
        JMenuBar jMenuBar1 = new javax.swing.JMenuBar();
        JMenu jMenu1 = new javax.swing.JMenu();
        JMenuItem jMenuItem1 = new javax.swing.JMenuItem();
        JMenuItem jMenuItem2 = new javax.swing.JMenuItem();
        JMenu jMenu2 = new javax.swing.JMenu();

        jMenu1.setText("Game");

        jMenuItem1.setText("Start game");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                board.initGame();
            }
        });
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Config");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfigDialog configDialog = new ConfigDialog(Main.this, true);
                configDialog.setVisible(true);
                scoreboard.reset();
                //jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem2);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("About ...");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);
    }

}











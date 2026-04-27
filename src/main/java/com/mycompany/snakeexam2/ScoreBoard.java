package com.mycompany.snakeexam2;

import javax.swing.*;

public class ScoreBoard extends JPanel implements Incrementer {

    private int score;
    private JLabel scoreLabel;

    public ScoreBoard() {
        super();
        scoreLabel = new JLabel();
        add(scoreLabel);
        reset();
    }

    @Override
    public void reset() {
        score = 0;
        displayScore();
    }

    @Override
    public void incrementScore(int increment) {
        score += increment;
        displayScore();
    }

    public void displayScore() {
        scoreLabel.setText("Score for " +
                Config.playerName +
                ": " + score);
    }
}

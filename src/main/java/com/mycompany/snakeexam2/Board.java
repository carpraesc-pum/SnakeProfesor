
package com.mycompany.snakeexam2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Board extends JPanel implements SpecialFoodRemover {

    public static final int NUM_ROWS = 20;
    public static final int NUM_COLS = 40;
    private Snake snake;
    private Food food;
    private Timer timer;
    private MyKeyAdapter keyAdapter;
    private boolean gameOver;
    private BufferedImage background;
    private Incrementer incrementer;
    private boolean turning;

    class MyKeyAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (snake.getDirection() != Direction.RIGHT && !turning) {
                        snake.setDirection(Direction.LEFT);
                        turning = true;
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (snake.getDirection() != Direction.LEFT && !turning) {
                        snake.setDirection(Direction.RIGHT);
                        turning = true;
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (snake.getDirection() != Direction.DOWN && !turning) {
                        snake.setDirection(Direction.UP);
                        turning = true;
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (snake.getDirection() != Direction.UP && !turning) {
                        snake.setDirection(Direction.DOWN);
                        turning = true;
                    }
                    break;
                case KeyEvent.VK_P:
                case KeyEvent.VK_SPACE:
                    if (timer.isRunning()) {
                        timer.stop();
                    } else {
                        timer.start();
                    }
                    break;
                default:
                    break;
            }
            repaint();
        }
    }

    public Board(Incrementer incrementer) {
        this.incrementer = incrementer;
    }

    public void initGame() {
        keyAdapter = new MyKeyAdapter();
        snake = new Snake();
        food = createFood();
        addKeyListener(keyAdapter);
        setFocusable(true);
        requestFocus();
        gameOver = false;
        incrementer.reset();
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
        timer = new Timer(Config.getDeltaTime(),
                new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        tick();
                    }
                });
        timer.start();
    }

    private void tick() {
        if (!snake.colides()) {
            snake.move();
            if (snake.eats(food)) {
                if (food instanceof SpecialFood) {
                    snake.incrementNodesToGrow(3);
                    incrementer.incrementScore(20);
                } else {
                    snake.incrementNodesToGrow(1);
                    incrementer.incrementScore(5);
                }
                food = createFood();
            }
        } else {
            gameOver();
        }
        repaint();
        turning = false;
    }

    public Food createFood() {
        // Creates randomly Normal or Special food.
        Random r = new Random();
        int num = r.nextInt(3);
        if (num == 0 ) {
            return new SpecialFood(snake, this);
        } else {
            return new Food(snake);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBlackBorder(g);

        if (snake != null) {
            snake.paint(g, getSize().width / Board.NUM_COLS,
                    getSize().height / Board.NUM_ROWS);
            food.paint(g, getSize().width / Board.NUM_COLS,
                    getSize().height / Board.NUM_ROWS);
            if (gameOver)
                printGameOver(g);
        }
        Toolkit.getDefaultToolkit().sync(); // To avoid jumps when no pressed key
    }

    @Override
    public void removeSpecialFood() {
        food = createFood();
    }

    private void drawBlackBorder(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, getWidth() / NUM_COLS * NUM_COLS,
                getHeight() / NUM_ROWS * NUM_ROWS);
    }

    private void gameOver() {
        Container c = getParent();
        if (timer != null)
            timer.stop();
        gameOver = true;
        repaint();
        System.out.println("Game Over");
    }

    private void printGameOver(Graphics g) {
        //G
        Util.drawSquare(g, 4, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 4, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 5, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 6, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 3, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 4, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 5, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 6, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 6, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 6, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 5, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        // A
        Util.drawSquare(g, 4, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 9, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 10, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 8, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 11, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 9, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 10, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //M
        Util.drawSquare(g, 4, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 14, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 15, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 16, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //E
        Util.drawSquare(g, 4, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 5, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 6, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 8, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 20, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 21, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 4, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 20, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 21, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 7, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 20, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 21, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 9, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //O
        Util.drawSquare(g, 11, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 13, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 14, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 15, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 16, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 17, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 14, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 15, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 16, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //V
        Util.drawSquare(g, 11, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 19, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 20, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 20, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 21, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 21, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //Util.drawSquare(g, 16, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //Util.drawSquare(g, 15, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 22, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 23, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 23, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //E
        Util.drawSquare(g, 11, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 25, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 26, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 27, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 28, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 26, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 27, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 28, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 26, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 27, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 28, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        //R
        Util.drawSquare(g, 11, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 30, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 31, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 11, 32, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 12, 33, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 13, 33, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);

        Util.drawSquare(g, 14, 31, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 14, 32, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 15, 32, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
        Util.drawSquare(g, 16, 33, Color.PINK, getWidth()/ NUM_COLS, getHeight() / NUM_ROWS);
    }


}

package com.mycompany.snakeexam2;

import java.awt.*;

public class SpecialFood extends Food {
    
    private int visibleMilliseconds;
    public static final int MAX_MILLISECONDS = 10000;
    public static final int MIN_MILLISECONDS = 3000;

    private SpecialFoodRemover foodRemover;
    
    public SpecialFood(Snake snake, SpecialFoodRemover foodRemover) {
        super(snake);
        this.foodRemover = foodRemover;
        visibleMilliseconds = (int) (Math.random()*(MAX_MILLISECONDS - MIN_MILLISECONDS) 
                                                + MIN_MILLISECONDS);
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(visibleMilliseconds);
                    foodRemover.removeSpecialFood();
                } catch (InterruptedException e) {
                    //
                }
            }
        }).start();
    }
    
    public void paint(Graphics g, int width, int height) {
        Util.drawSquare(g, getRow(), getCol(), Color.magenta, width, height);
    }
    
}

package com.mycompany.snakeexam2;

public class Config {
    public static String playerName;
    private static int deltaTime = 300;
    public static int level = 1;
    public static int getDeltaTime() {
        switch (level) {
            case 0: return 500;
            case 1: return 200;
            case 2: return 100;
            case 3: return 40;
        }
        return 500;
    }
}

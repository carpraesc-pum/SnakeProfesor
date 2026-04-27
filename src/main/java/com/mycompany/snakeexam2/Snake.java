package com.mycompany.snakeexam2;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Snake {

    private ArrayList<Node> body;
    private Direction direction;
    private int nodesToGrow;

    public Snake() {
        body = new ArrayList<Node>();
        body.add(new Node(Board.NUM_ROWS/2, Board.NUM_COLS/2));
        body.add(new Node(Board.NUM_ROWS/2, Board.NUM_COLS/2 - 1));
        body.add(new Node(Board.NUM_ROWS/2, Board.NUM_COLS/2 - 2));
        body.add(new Node(Board.NUM_ROWS/2, Board.NUM_COLS/2 - 3));
        direction = Direction.RIGHT;
        nodesToGrow = 0;
    }

    public Direction getDirection() {
        return direction;
    }

    public void incrementNodesToGrow(int numNodes) {
        nodesToGrow += numNodes;
    }

    public List<Node> getBody() {
        return body;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void paint(Graphics g, int squareWidth, int squareHeight) {
        boolean firstNode = true;
        Color color;
        for (Node node: body) {
            if (firstNode) {
                color = Color.red;
                firstNode = false;
            } else {
                color = Color.yellow;
            }
            Util.drawSquare(g, node.getRow(), node.getCol(), color, squareWidth, squareHeight);
        }
    }

    public Node calculateNextNode() {
        Node head = body.get(0);
        int newRow = head.getRow();
        int newCol = head.getCol();
        switch (direction) {
            case UP: newRow --;
                break;
            case DOWN: newRow ++;
                break;
            case LEFT: newCol --;
                break;
            case RIGHT: newCol ++;
                break;
        }
        return new Node(newRow, newCol);
    }

    public boolean canMove() {
        Node nextNode = calculateNextNode();
        return canMoveTo(nextNode);
    }

    public boolean canMoveTo(Node nextNode) {
        if (nextNode.getRow() < 0 || nextNode.getRow() >= Board.NUM_ROWS ||
                nextNode.getCol() < 0 || nextNode.getCol() >= Board.NUM_COLS) {
            return false;
        }
        return true;
    }

    public void move() {
        Node nextNode = calculateNextNode();
        body.add(0, nextNode);
        if (nodesToGrow == 0) {
            removeLastNode();
        } else {
            nodesToGrow --;
        }
    }

    public void removeLastNode() {
        body.remove(body.size() - 1);
    }

    public boolean colides() {
        Node nextNode = calculateNextNode();
        if (!canMoveTo(nextNode) || colidesWithItself(nextNode)) {
            return true;
        }
        return false;

    }

    public boolean colidesWithItself(Node nextNode) {
        int row = nextNode.getRow();
        int col = nextNode.getCol();
        for (int i = 0; i< body.size(); i++) {
            if (body.get(i).getRow() == row && body.get(i).getCol() == col) {
                return  true;
            }
        }
        return false;
    }

    public boolean eats(Food food) {
        Node head = body.get(0);
        if (food.getRow() == head.getRow() &&
                food.getCol() == head.getCol()) {
            return true;
        } else {
            return false;
        }
    }

    public boolean contains(Node node) {
        for (int i = 0; i< body.size(); i++) {
            if (body.get(i).getRow() == node.getRow() &&
                body.get(i).getCol() == node.getCol()) {
                return true;
            }
        }
        return false;
    }
}

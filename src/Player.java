import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Player {
    private double positionX;
    private double positionY;
    private final double radius;
    private final double speed;

    public Player(double radius, double speed) {
        this.radius = radius;
        this.speed = speed;
        reset();
    }

    public void reset() {
        positionX = 0.5;
        positionY = 0.5;
    }

    public void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            moveUp();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            moveDown();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            moveLeft();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            moveRight();
        }
        constrainToBoundaries();
    }

    public void moveUp() {
        positionY += speed;
    }

    public void moveDown() {
        positionY -= speed;
    }

    public void moveLeft() {
        positionX -= speed;
    }

    public void moveRight() {
        positionX += speed;
    }

    private void constrainToBoundaries() {
        if (positionX > 1) {
            positionX = 1;
        }
        if (positionX < 0) {
            positionX = 0;
        }
        if (positionY > 1) {
            positionY = 1;
        }
        if (positionY < 0) {
            positionY = 0;
        }
    }

    public double getDistanceTo(Ball ball) {
        double deltaX = positionX - ball.getPositionX();
        double deltaY = positionY - ball.getPositionY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    public void draw() {
        StdDraw.setPenColor(Color.black);
        StdDraw.filledCircle(positionX, positionY, radius);
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    public double getRadius() {
        return radius;
    }
}

import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double positionX;
    private double positionY;
    private double velocityX;
    private double velocityY;
    private final double radius;
    private static final double LOWER_VELOCITY = 0.005;
    private static final double UPPER_VELOCITY = 0.01;

    public Ball(double radius) {
        this.radius = radius;
        this.positionX = Math.random();
        this.positionY = Math.random();
        this.velocityX = generateRandomVelocity();
        this.velocityY = generateRandomVelocity();
    }

    private double generateRandomVelocity() {
        return Math.random() * (UPPER_VELOCITY - LOWER_VELOCITY) + LOWER_VELOCITY;
    }

    public void update() {
        positionX += velocityX;
        positionY += velocityY;
        handleWallCollision();
    }

    public void handleWallCollision() {
        if (positionX + radius > 1 || positionX - radius < 0) {
            velocityX = -velocityX;
        }
        if (positionY + radius > 1 || positionY - radius < 0) {
            velocityY = -velocityY;
        }
    }

    public void handleCollisionWith(Ball other) {
        double distance = getDistanceTo(other);
        if (distance < 2 * radius) {
            velocityX = -velocityX;
            velocityY = -velocityY;
        }
    }

    public double getDistanceTo(Ball other) {
        double deltaX = positionX - other.positionX;
        double deltaY = positionY - other.positionY;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    public double getDistanceTo(double otherX, double otherY) {
        double deltaX = positionX - otherX;
        double deltaY = positionY - otherY;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    public void draw() {
        StdDraw.setPenColor(Color.red);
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

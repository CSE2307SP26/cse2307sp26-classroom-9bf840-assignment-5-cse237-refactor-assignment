import java.awt.Color;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double x;
    private double y;
    private double velocityX;
    private double velocityY;
    private final double radius;

    public Ball(double radius, double minSpeed, double maxSpeed) {
        this.radius = radius;
        this.x = Math.random();
        this.y = Math.random();
        this.velocityX = Math.random() * (maxSpeed - minSpeed) + minSpeed;
        this.velocityY = Math.random() * (maxSpeed - minSpeed) + minSpeed;
    }

    public void move() {
        x += velocityX;
        y += velocityY;
    }

    public void bounceOffWalls() {
        if (x + radius > 1 || x - radius < 0) {
            velocityX = -velocityX;
        }
        if (y + radius > 1 || y - radius < 0) {
            velocityY = -velocityY;
        }
    }

    public boolean collidesWith(Ball other) {
        double distance = distanceTo(other.x, other.y);
        return distance < radius + other.radius;
    }

    public boolean collidesWithPlayer(Player player) {
        double distance = distanceTo(player.getX(), player.getY());
        return distance < radius + player.getRadius();
    }

    public void reverseVelocity() {
        velocityX = -velocityX;
        velocityY = -velocityY;
    }

    public void draw() {
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(x, y, radius);
    }

    private double distanceTo(double otherX, double otherY) {
        return Math.sqrt(Math.pow(x - otherX, 2) + Math.pow(y - otherY, 2));
    }
}

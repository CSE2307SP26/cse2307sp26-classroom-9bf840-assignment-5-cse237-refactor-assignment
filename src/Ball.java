import java.awt.Color;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private static final double SPEED_MIN = 0.005;
    private static final double SPEED_MAX = 0.01;
    private static final double RADIUS = 0.025;
    
    private double x;
    private double y;
    private double xVelocity;
    private double yVelocity;
    
    public Ball() {
        randomizePosition();
        randomizeVelocity();
    }
    
    public void randomizePosition() {
        x = Math.random();
        y = Math.random();
    }
    
    public void randomizeVelocity() {
        xVelocity = randomSpeed();
        yVelocity = randomSpeed();
    }
    
    private double randomSpeed() {
        return Math.random() * (SPEED_MAX - SPEED_MIN) + SPEED_MIN;
    }
    
    public void updatePosition() {
        x += xVelocity;
        y += yVelocity;
    }
    
    public void handleWallCollision() {
        if (x + RADIUS > 1 || x - RADIUS < 0) {
            xVelocity = -xVelocity;
        }
        if (y + RADIUS > 1 || y - RADIUS < 0) {
            yVelocity = -yVelocity;
        }
    }
    
    public void handleBallCollision(Ball other) {
        if (this != other && this.collidesWith(other)) {
            xVelocity = -xVelocity;
            yVelocity = -yVelocity;
        }
    }
    
    public boolean collidesWith(Ball other) {
        double dx = x - other.x;
        double dy = y - other.y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < 2 * RADIUS;
    }
    
    public boolean collidesWith(Player player) {
        double dx = x - player.getX();
        double dy = y - player.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < 2 * RADIUS;  // Matches original
    }
    
    public void draw() {
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(x, y, RADIUS);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
}
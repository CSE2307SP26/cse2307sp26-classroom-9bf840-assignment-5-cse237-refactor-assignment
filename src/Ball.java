import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Ball {

    private static final double RADIUS = 0.025;
    private static final double MIN_VELOCITY = 0.005;
    private static final double MAX_VELOCITY = 0.01;

    private double xPositionOfBalls, yPositionOfBalls, xVelocity, yVelocity;

    public Ball() {
        xPositionOfBalls = Math.random();
        yPositionOfBalls = Math.random();
        xVelocity = randomVelocity();
        yVelocity = randomVelocity();
    }

    private static double randomVelocity() {
        return Math.random() * (MAX_VELOCITY - MIN_VELOCITY) + MIN_VELOCITY;
    }

    public void update() {
        xPositionOfBalls += xVelocity;
        yPositionOfBalls += yVelocity;
        bounceOffWalls();
    }

    private void bounceOffWalls() {
        if (xPositionOfBalls + RADIUS > 1 || xPositionOfBalls - RADIUS < 0) xVelocity = -xVelocity;
        if (yPositionOfBalls + RADIUS > 1 || yPositionOfBalls - RADIUS < 0) yVelocity = -yVelocity;
    }

    public void resolveCollisionWith(Ball other) {
        if (distanceTo(other.xPositionOfBalls, other.yPositionOfBalls) < 2 * RADIUS) {
            xVelocity = -xVelocity;
            yVelocity = -yVelocity;
        }
    }

    public boolean isCollidingWith(Player player) {
        return distanceTo(player.getPlayerXPosition(), player.getPlayerYPosition()) < 2 * RADIUS;
    }

    private double distanceTo(double xPosition, double yPosition) {
        return Math.sqrt(Math.pow(xPositionOfBalls - xPosition, 2) + Math.pow(yPositionOfBalls - yPosition, 2));
    }

    public void draw() {
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(xPositionOfBalls, yPositionOfBalls, RADIUS);
    }
}
import edu.princeton.cs.introcs.StdDraw;

public class Ball {

    private double x;
    private double y;
    private double xVelocity;
    private double yVelocity;
    private final double radius;

    public Ball(double x, double y, double xVelocity, double yVelocity, double radius) {
        this.x = x;
        this.y = y;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.radius = radius;
    }

    public void move() {
        x += xVelocity;
        y += yVelocity;
    }

    public void bounceOffWalls() {
        if (x + radius > 1.0 || x - radius < 0.0) {
            xVelocity = -xVelocity;
        }
        if (y + radius > 1.0 || y - radius < 0.0) {
            yVelocity = -yVelocity;
        }
    }

    public void reverseDirection() {
        xVelocity = -xVelocity;
        yVelocity = -yVelocity;
    }

    public boolean isTouching(Ball otherBall) {
        double dx = x - otherBall.x;
        double dy = y - otherBall.y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < radius * 2;
    }

    public boolean isTouching(double otherX, double otherY) {
        double dx = x - otherX;
        double dy = y - otherY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < radius * 2;
    }

    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }
}


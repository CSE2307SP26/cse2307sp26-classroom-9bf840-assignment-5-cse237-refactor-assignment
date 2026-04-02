import edu.princeton.cs.introcs.StdDraw;

public class Player {

    private double x;
    private double y;
    private final double speed;
    private final double radius;

    public Player(double x, double y, double speed, double radius) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.radius = radius;
    }

    public void moveUp() {
        y += speed;
    }

    public void moveDown() {
        y -= speed;
    }

    public void moveLeft() {
        x -= speed;
    }

    public void moveRight() {
        x += speed;
    }

    public void keepInBounds() {
        if (x > 1.0) x = 1.0;
        if (x < 0.0) x = 0.0;
        if (y > 1.0) y = 1.0;
        if (y < 0.0) y = 0.0;
    }

    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double x;
    private double y;
    private double velocityX;
    private double velocityY;
    private double radius;

    public Ball(double startX, double startY, double velocityX, double velocityY, double radius) {
        this.x = startX;
        this.y = startY;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.radius = radius;
    }

    public void move() {
        x = x + velocityX;
        y = y + velocityY;
        
        if(x + radius > 1 || x - radius < 0) { 
            velocityX = -velocityX;
        }
        if(y + radius > 1 || y - radius < 0) { 
            velocityY = -velocityY;
        }
    }

    public void reverseDirection() {
        velocityX = -velocityX;
        velocityY = -velocityY;
    }

    public void draw() {
        StdDraw.setPenColor(Color.red);
        StdDraw.filledCircle(x, y, radius);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }
}
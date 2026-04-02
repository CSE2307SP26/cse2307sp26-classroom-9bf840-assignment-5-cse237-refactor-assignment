import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {
    private double x;
    private double y;
    private final double speed;
    private final double radius;

    public Player(double startX, double startY, double speed, double radius) {
        this.x = startX;
        this.y = startY;
        this.speed = speed;
        this.radius = radius;
    }

    public void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            y += speed;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            y -= speed;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            x -= speed;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            x += speed;
        }
        clampToBounds();
    }

    public void reset() {
        x = 0.5;
        y = 0.5;
    }

    public void draw() {
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledCircle(x, y, radius);
    }

    private void clampToBounds() {
        if (x > 1) x = 1;
        if (x < 0) x = 0;
        if (y > 1) y = 1;
        if (y < 0) y = 0;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }
}

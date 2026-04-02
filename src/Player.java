import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Player {
    private double x;
    private double y;
    private double speed;
    private double radius;

    public Player(double startX, double startY, double speed, double radius) {
        this.x = startX;
        this.y = startY;
        this.speed = speed;
        this.radius = radius;
    }

    public void handleInput() {
        if(StdDraw.isKeyPressed(KeyEvent.VK_W)) y += speed;
        if(StdDraw.isKeyPressed(KeyEvent.VK_S)) y -= speed;
        if(StdDraw.isKeyPressed(KeyEvent.VK_A)) x -= speed;
        if(StdDraw.isKeyPressed(KeyEvent.VK_D)) x += speed;

        if(x > 1) x = 1;
        if(x < 0) x = 0;
        if(y > 1) y = 1;
        if(y < 0) y = 0;
    }

    public void draw() {
        StdDraw.setPenColor(Color.black);
        StdDraw.filledCircle(x, y, radius);
    }

    public double getX() { return x; }
    public double getY() { return y; }
}
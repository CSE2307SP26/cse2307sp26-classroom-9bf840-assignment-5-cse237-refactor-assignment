import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {
    public static final double RADIUS = 0.025;
    private static final double SPEED = 0.01;
    
    private double x;
    private double y;
    
    public Player() {
        x = 0.5;
        y = 0.5;
    }
    
    public void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) y += SPEED;
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) y -= SPEED;
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) x -= SPEED;
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) x += SPEED;
        
        x = clamp(x, 0, 1);
        y = clamp(y, 0, 1);
    }
    
    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
    
    public void draw() {
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledCircle(x, y, RADIUS);
    }
    
    public void reset() {
        x = 0.5;
        y = 0.5;
    }
    
    // Getters
    public double getX() { return x; }
    public double getY() { return y; }
}
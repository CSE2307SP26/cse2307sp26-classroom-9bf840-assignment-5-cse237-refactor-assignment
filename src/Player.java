import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {
    private double x,y;
    private double velocity;
    private double radius;

    public Player (double x, double y, double velocity, double radius) {

        this.x =0.5;
        this.y = 0.5;
        this.velocity = velocity;
        this.radius = radius;
    }

    public void playerMove() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_LEFT)) {
            x -= velocity;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_RIGHT)) {
            x += velocity;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_UP)) {
            y += velocity;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_DOWN)) {
            y -= velocity;
        }

        if (x > 1) {
            x = 1;
        }
        if (x < 0){
            x = 0;
        } 
        if (y > 1) {
            y = 1;
            
        }
        if (y < 0) {
            y = 0;    
        }

    }

    public void draw() {
        StdDraw.setPenColor(Color.BLUE);
        StdDraw.filledCircle(x, y, radius);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }

    public void reset() {
        x = 0.5;
        y = 0.5;
}
}
 
import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double x,y;
    private double xVelocity, yVelocity;
    private double radius;

    public Ball (double x, double y, double xVelocity, double yVelocity, double radius) {

        this.x = Math.random();
        this.y = Math.random();
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.radius = radius;


    }

    public void ballMove(){
        x += xVelocity;
        y += yVelocity;

        if(x + radius > 1 || x - radius < 0) {
            xVelocity = -xVelocity;
        }
        if(y + radius > 1 || y - radius < 0) {
            yVelocity = -yVelocity;
        }
    }

    public void ballDraw(){
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(x, y, radius);
    }

    public boolean collidesWith(Ball other) {
        double d = Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
        return d < 2 * radius;
    }


    public boolean collidesWithPlayer(Player player) {
        double d = Math.sqrt(Math.pow(x - player.getX(), 2) + Math.pow(y - player.getY(), 2));
        return d < radius + player.getRadius();
    }

    public void Bounce(){
        xVelocity = -xVelocity;
        yVelocity = -yVelocity;
    }


}
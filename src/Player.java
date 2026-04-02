import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Player {

    private static final double RADIUS = 0.025;
    private static final double SPEED = 0.01;

    private double playerXPosition, playerYPosition;

    public Player() {
        reset();
    }

    public void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) playerYPosition = Math.min(1, playerYPosition + SPEED);
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) playerYPosition = Math.max(0, playerYPosition - SPEED);
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) playerXPosition = Math.max(0, playerXPosition - SPEED);
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) playerXPosition = Math.min(1, playerXPosition + SPEED);
    }

    public void reset() {
        playerXPosition = 0.5;
        playerYPosition = 0.5;
    }

    public void draw() {
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledCircle(playerXPosition, playerYPosition, RADIUS);
    }

    public double getPlayerXPosition() { return playerXPosition; }
    public double getPlayerYPosition() { return playerYPosition; }
}
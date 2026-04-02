import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Player {
    double xPosition;
    double yPosition;
    double radius;
    double playerSpeed;

    public Player(double xPosition, double yPosition, double radius, double playerSpeed) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.radius = radius;
        this.playerSpeed = playerSpeed;
    }

    public void pressesKey() {
        if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
			yPosition = yPosition + playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				yPosition = yPosition - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				xPosition = xPosition - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				xPosition = xPosition + playerSpeed;
			}
        stayOnScreen();

    }

    private void stayOnScreen() {
        if(xPosition > 1) {
            xPosition = 1;
        }
        if(xPosition < 0) {
            xPosition = 0;
        }
        if(yPosition > 1) {
            yPosition = 1;
        }
        if(yPosition < 0) {
            yPosition = 0;
        }
    }

    public void draw() {
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.filledCircle(xPosition, yPosition, radius);
    }
}

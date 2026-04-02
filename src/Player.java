import edu.princeton.cs.introcs.StdDraw;
import java.awt.event.KeyEvent;
import java.awt.Color;

public class Player {
    private double playerXCoordinate;
    private double playerYCoordinate;
    private double playerMovement;
    private double radius;

    public Player(double playerXCoordinate, double playerYCoordinate, double playerMovement, double radius) {
        this.playerXCoordinate = playerXCoordinate;
        this.playerYCoordinate = playerYCoordinate;
        this.playerMovement = playerMovement;
        this.radius = radius;
    }

    public void playerMove() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            playerYCoordinate = playerYCoordinate + playerMovement;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            playerYCoordinate = playerYCoordinate - playerMovement;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            playerXCoordinate = playerXCoordinate - playerMovement;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            playerXCoordinate = playerXCoordinate + playerMovement;
        }

        if (playerXCoordinate > 1) {
            playerXCoordinate = 1;
        }
        if (playerXCoordinate < 0) {
            playerXCoordinate = 0;
        }
        if (playerYCoordinate > 1) {
            playerYCoordinate = 1;
        }
        if (playerYCoordinate < 0) {
            playerYCoordinate = 0;
        }
    }

    public void drawPlayer() {
        StdDraw.setPenColor(Color.black);
        StdDraw.filledCircle(playerXCoordinate, playerYCoordinate, radius);
    }

    public void setPlayerCoordinates(double newX, double newY){
        playerXCoordinate = newX;
		playerYCoordinate = newY;
    }

    public double getRadius(){
        return this.radius;
    }

    public double getX(){
        return this.playerXCoordinate;
    }
    public double getY(){
        return this.playerYCoordinate;
    }
}

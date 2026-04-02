import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {

	private double playerX;
	private double playerY;
	private double playerSpeed;

    //contructor for player class
	public Player(double playerX, double playerY, double playerSpeed) {
		this.playerX = playerX;
		this.playerY = playerY;
		this.playerSpeed = playerSpeed;
	}

    public void movePlayer() {
		if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
			playerY = playerY + playerSpeed;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
			playerY = playerY - playerSpeed;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
			playerX = playerX - playerSpeed;
		}
		if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
			playerX = playerX + playerSpeed;
		}
	}

    public void keepAllInBounds() {
		if (playerX > 1) {
			playerX = 1;
		}
		if (playerX < 0) {
			playerX = 0;
		}
		if (playerY > 1) {
			playerY = 1;
		}
		if (playerY < 0) {
			playerY = 0;
		}
	}

    public void resetPlayerPosition() {
		playerX = 0.5;
		playerY = 0.5;
	}

    public double getPlayerX() {
		return playerX;
	}

	public double getPlayerY() {
		return playerY;
	}

}

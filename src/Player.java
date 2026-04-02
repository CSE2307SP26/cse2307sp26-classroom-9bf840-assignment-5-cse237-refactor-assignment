import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {

	private double x;
	private double y;
	private double speed;
	private double radius;

	public Player(double x, double y, double speed, double radius) {
		this.x = x;
		this.y = y;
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
		clampPosition();
	}

	private void clampPosition() {
		x = Math.max(0, Math.min(1, x));
		y = Math.max(0, Math.min(1, y));
	}

	public void resetToCenter() {
		x = 0.5;
		y = 0.5;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public void draw() {
		StdDraw.setPenColor(Color.BLACK);
		StdDraw.filledCircle(x, y, radius);
	}
}
